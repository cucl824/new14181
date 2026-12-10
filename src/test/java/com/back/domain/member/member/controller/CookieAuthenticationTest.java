package com.back.domain.member.member.controller;

import com.back.domain.member.member.service.MemberService;
import com.back.domain.post.post.service.PostService;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") @Transactional
class CookieAuthenticationTest {
    @Autowired MockMvc mvc;
    @Autowired MemberService members;
    @Autowired PostService posts;

    @Test void login_cookie_alone_can_read_own_profile() throws Exception {
        Cookie cookie=mvc.perform(post("/api/v1/members/login")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username":"user2","password":"1234"}
                        """))
                .andExpect(status().isOk()).andReturn().getResponse().getCookie("apiKey");
        assertNotNull(cookie);
        mvc.perform(get("/api/v1/members/me").cookie(cookie))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(members.findByUsername("user2").orElseThrow().getId()))
                .andExpect(jsonPath("$.data.apiKey").doesNotExist());
    }
    @Test void different_header_member_has_precedence_over_cookie_member() throws Exception {
        var headerMember=members.findByUsername("user1").orElseThrow();
        var cookieMember=members.findByUsername("user2").orElseThrow();
        mvc.perform(get("/api/v1/members/me")
                .header("Authorization","Bearer "+headerMember.getApiKey())
                .cookie(new Cookie("apiKey",cookieMember.getApiKey())))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(headerMember.getId()));
    }
    @Test void cookie_authentication_still_enforces_post_ownership() throws Exception {
        var other=members.findByUsername("user2").orElseThrow();
        String title=posts.findById(1).orElseThrow().getTitle();
        mvc.perform(put("/api/v1/posts/1").cookie(new Cookie("apiKey",other.getApiKey()))
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"title":"우회 시도","content":"쿠키도 작성자 검사가 필요합니다."}
                        """))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.resultCode").value("403-1"));
        assertEquals(title,posts.findById(1).orElseThrow().getTitle());
    }
    @Test void cookie_logout_does_not_revoke_the_database_api_key() throws Exception {
        String key=members.findByUsername("user1").orElseThrow().getApiKey();
        mvc.perform(delete("/api/v1/members/logout").cookie(new Cookie("apiKey",key)))
                .andExpect(status().isOk()).andExpect(cookie().maxAge("apiKey",0));
        mvc.perform(get("/api/v1/members/me").header("Authorization","Bearer "+key))
                .andExpect(status().isOk());
    }
}
