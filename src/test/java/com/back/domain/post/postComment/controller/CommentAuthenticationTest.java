package com.back.domain.post.postComment.controller;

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
class CommentAuthenticationTest {
    @Autowired MockMvc mvc;
    @Autowired MemberService members;
    @Autowired PostService posts;
    static final String BODY = """
            {"content":"로그인한 회원이 작성하는 댓글입니다."}
            """;

    @Test
    void comment_author_is_the_authenticated_member_not_fixed_user1() throws Exception {
        var user2 = members.findByUsername("user2").orElseThrow();
        mvc.perform(post("/api/v1/posts/1/comments").header("Authorization","Bearer "+user2.getApiKey())
                .contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.data.authorId").value(user2.getId()))
                .andExpect(jsonPath("$.data.authorName").value(user2.getName()));
    }

    @Test
    void missing_header_does_not_create_a_comment() throws Exception {
        int before = posts.findById(1).orElseThrow().getComments().size();
        mvc.perform(post("/api/v1/posts/1/comments").contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isBadRequest());
        assertEquals(before,posts.findById(1).orElseThrow().getComments().size());
    }

    @Test
    void invalid_key_does_not_create_a_comment() throws Exception {
        int before = posts.findById(1).orElseThrow().getComments().size();
        mvc.perform(post("/api/v1/posts/1/comments")
                .header("Authorization","Bearer 00000000-0000-0000-0000-000000000000")
                .contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isUnauthorized());
        assertEquals(before,posts.findById(1).orElseThrow().getComments().size());
    }
}
