package com.back.domain.member.member.controller;

import com.back.domain.member.member.service.MemberService;
import com.back.domain.post.post.service.PostService;
import com.back.standard.util.Ut;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") @Transactional
class JwtRequestFlowTest {
    @Autowired MockMvc mvc;
    @Autowired MemberService members;
    @Autowired PostService posts;
    @Value("${custom.jwt.secretKey}") String secret;
    private void expectMember(String key,String token,String username) throws Exception {
        mvc.perform(get("/api/v1/members/me").header("Authorization","Bearer "+key+" "+token))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(members.findByUsername(username).orElseThrow().getId()));
    }
    @Test void valid_jwt_member_has_precedence_over_different_api_key_member() throws Exception {
        var user2=members.findByUsername("user2").orElseThrow();
        expectMember("user1",members.genAccessToken(user2),"user2");
    }
    @Test void login_cookies_include_both_values_and_authenticate() throws Exception {
        var response=mvc.perform(post("/api/v1/members/login").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username":"user2","password":"1234"}
                        """))
                .andExpect(status().isOk()).andReturn().getResponse();
        for(String name:new String[]{"apiKey","accessToken"}) {
            var cookie=response.getCookie(name); assertNotNull(cookie);
            assertTrue(cookie.isHttpOnly()); assertEquals("/",cookie.getPath());
        }
        mvc.perform(get("/api/v1/members/me").cookie(response.getCookies()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(members.findByUsername("user2").orElseThrow().getId()));
    }
    @Test void invalid_jwt_falls_back_to_valid_api_key() throws Exception { expectMember("user2","broken-token","user2"); }
    @Test void expired_jwt_falls_back_to_valid_api_key() throws Exception {
        expectMember("user2",Ut.jwt.toString(secret,-30,Map.of("id",3,"username","user1")),"user2");
    }
    @Test void invalid_jwt_and_unknown_api_key_are_401() throws Exception {
        mvc.perform(get("/api/v1/members/me").header("Authorization","Bearer unknown-key broken-token"))
                .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.resultCode").value("401-3"));
    }
    @Test void access_cookie_without_api_key_is_401() throws Exception {
        String jwt=members.genAccessToken(members.findByUsername("user1").orElseThrow());
        mvc.perform(get("/api/v1/members/me").cookie(new Cookie("accessToken",jwt)))
                .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.resultCode").value("401-1"));
    }
    @Test void signed_but_wrong_member_claims_fall_back_instead_of_500() throws Exception {
        expectMember("user2",Ut.jwt.toString(secret,60,Map.of("id","wrong-type","username","user1")),"user2");
    }
    @Test void empty_bearer_is_401_instead_of_array_index_failure() throws Exception {
        mvc.perform(get("/api/v1/members/me").header("Authorization","Bearer "))
                .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.resultCode").value("401-1"));
    }
    @Test void jwt_authenticated_member_still_cannot_modify_another_members_post() throws Exception {
        String title=posts.findById(1).orElseThrow().getTitle();
        String jwt=members.genAccessToken(members.findByUsername("user2").orElseThrow());
        mvc.perform(put("/api/v1/posts/1").header("Authorization","Bearer user1 "+jwt)
                .contentType(MediaType.APPLICATION_JSON).content("""
                        {"title":"우회 시도","content":"JWT도 작성자 인가를 통과해야 합니다."}
                        """))
                .andExpect(status().isForbidden());
        assertEquals(title,posts.findById(1).orElseThrow().getTitle());
    }

    @Test void jwt_post_response_contains_the_authenticated_authors_name() throws Exception {
        var member=members.findByUsername("user2").orElseThrow();
        String jwt=members.genAccessToken(member);
        mvc.perform(post("/api/v1/posts").header("Authorization","Bearer ignored-key "+jwt)
                .contentType(MediaType.APPLICATION_JSON).content("""
                        {"title":"JWT 작성자 이름","content":"인증 스냅샷과 응답 표시 이름을 구분합니다."}
                        """))
                .andExpect(status().isCreated()).andExpect(jsonPath("$.data.authorName").value(member.getName()));
    }
}
