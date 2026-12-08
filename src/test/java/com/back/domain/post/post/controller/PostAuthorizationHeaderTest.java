package com.back.domain.post.post.controller;

import com.back.domain.member.member.service.MemberService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("test")
@Transactional
class PostAuthorizationHeaderTest {
    @Autowired MockMvc mvc;
    @Autowired MemberService memberService;
    private static final String BODY = """
            {"title":"헤더 테스트","content":"인증 정보 전달 위치를 확인합니다."}
            """;

    @Test
    void query_key_alone_no_longer_authenticates_post_creation() throws Exception {
        String apiKey = memberService.findByUsername("user1").orElseThrow().getApiKey();
        mvc.perform(post("/api/v1/posts").param("apiKey", apiKey)
                .contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.resultCode").value("400-1"))
                .andExpect(jsonPath("$.msg").value(org.hamcrest.Matchers.startsWith("Authorization-NotBlank-")));
    }

    @Test
    void unknown_header_key_is_unauthorized() throws Exception {
        mvc.perform(post("/api/v1/posts")
                .header("Authorization", "Bearer 00000000-0000-0000-0000-000000000000")
                .contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.resultCode").value("401-1"));
    }
}
