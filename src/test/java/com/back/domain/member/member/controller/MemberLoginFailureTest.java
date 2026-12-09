package com.back.domain.member.member.controller;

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
class MemberLoginFailureTest {
    @Autowired MockMvc mvc;

    @Test
    void missing_member_is_401_1() throws Exception {
        mvc.perform(post("/api/v1/members/login").contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"missing-user","password":"1234"}
                    """))
                .andExpect(status().isUnauthorized())
                .andExpect(header().doesNotExist("Set-Cookie"))
                .andExpect(jsonPath("$.resultCode").value("401-1"));
    }

    @Test
    void wrong_password_is_401_2() throws Exception {
        mvc.perform(post("/api/v1/members/login").contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"user1","password":"wrong"}
                    """))
                .andExpect(status().isUnauthorized())
                .andExpect(header().doesNotExist("Set-Cookie"))
                .andExpect(jsonPath("$.resultCode").value("401-2"));
    }

    @Test
    void empty_credentials_are_bad_request() throws Exception {
        mvc.perform(post("/api/v1/members/login").contentType(MediaType.APPLICATION_JSON)
                .content("""
                    {"username":"","password":""}
                    """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.resultCode").value("400-1"));
    }
}
