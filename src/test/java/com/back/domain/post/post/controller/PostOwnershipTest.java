package com.back.domain.post.post.controller;

import com.back.domain.member.member.service.MemberService;
import com.back.domain.post.post.service.PostService;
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
class PostOwnershipTest {
    @Autowired MockMvc mvc;
    @Autowired MemberService members;
    @Autowired PostService posts;
    static final String BODY = """
            {"title":"변경 시도","content":"다른 회원의 글은 변경할 수 없어야 합니다."}
            """;

    @Test
    void another_member_cannot_modify_the_post() throws Exception {
        String title = posts.findById(1).orElseThrow().getTitle();
        String key = members.findByUsername("user2").orElseThrow().getApiKey();
        mvc.perform(put("/api/v1/posts/1").header("Authorization","Bearer "+key)
                .contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isForbidden()).andExpect(jsonPath("$.resultCode").value("403-1"));
        assertEquals(title, posts.findById(1).orElseThrow().getTitle());
    }

    @Test
    void modification_without_authentication_is_rejected() throws Exception {
        mvc.perform(put("/api/v1/posts/1").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isUnauthorized());
    }
    @Test
    void another_member_cannot_delete_the_post_or_its_comments() throws Exception {
        int comments = posts.findById(1).orElseThrow().getComments().size();
        String key = members.findByUsername("user2").orElseThrow().getApiKey();
        mvc.perform(delete("/api/v1/posts/1").header("Authorization","Bearer "+key))
                .andExpect(status().isForbidden())
                .andExpect(jsonPath("$.msg").value("1번 글 삭제 권한이 없습니다."));
        assertEquals(comments, posts.findById(1).orElseThrow().getComments().size());
    }

    @Test
    void deletion_without_authentication_is_rejected() throws Exception {
        mvc.perform(delete("/api/v1/posts/1")).andExpect(status().isUnauthorized());
        assertTrue(posts.findById(1).isPresent());
    }
}
