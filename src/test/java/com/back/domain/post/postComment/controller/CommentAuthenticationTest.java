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
                .andExpect(status().isUnauthorized());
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
    @Test
    void another_member_cannot_modify_a_comment() throws Exception {
        String before = posts.findById(1).orElseThrow().findCommentById(1).orElseThrow().getContent();
        String key = members.findByUsername("user2").orElseThrow().getApiKey();
        mvc.perform(put("/api/v1/posts/1/comments/1").header("Authorization","Bearer "+key)
                .contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isForbidden());
        assertEquals(before,posts.findById(1).orElseThrow().findCommentById(1).orElseThrow().getContent());
    }

    @Test
    void another_member_cannot_delete_a_comment() throws Exception {
        String key = members.findByUsername("user2").orElseThrow().getApiKey();
        mvc.perform(delete("/api/v1/posts/1/comments/1").header("Authorization","Bearer "+key))
                .andExpect(status().isForbidden());
        assertTrue(posts.findById(1).orElseThrow().findCommentById(1).isPresent());
    }

    @Test
    void post_owner_cannot_modify_another_members_comment() throws Exception {
        String key = members.findByUsername("user1").orElseThrow().getApiKey();
        mvc.perform(put("/api/v1/posts/1/comments/3").header("Authorization","Bearer "+key)
                .contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isForbidden());
    }

    @Test
    void comment_from_another_post_cannot_be_selected_by_changing_the_path() throws Exception {
        String key = members.findByUsername("user3").orElseThrow().getApiKey();
        mvc.perform(put("/api/v1/posts/1/comments/4").header("Authorization","Bearer "+key)
                .contentType(MediaType.APPLICATION_JSON).content(BODY))
                .andExpect(status().isNotFound());
        assertTrue(posts.findById(2).orElseThrow().findCommentById(4).isPresent());
    }

    @Test
    void comment_deletion_without_authentication_is_rejected() throws Exception {
        mvc.perform(delete("/api/v1/posts/1/comments/1")).andExpect(status().isUnauthorized());
        assertTrue(posts.findById(1).orElseThrow().findCommentById(1).isPresent());
    }
}
