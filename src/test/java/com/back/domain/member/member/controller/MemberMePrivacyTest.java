package com.back.domain.member.member.controller;

import com.back.domain.member.member.service.MemberService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") @Transactional
class MemberMePrivacyTest {
    @Autowired MockMvc mvc;
    @Autowired MemberService members;
    @Test void me_returns_authenticated_user_and_excludes_credentials() throws Exception {
        var user2=members.findByUsername("user2").orElseThrow();
        mvc.perform(get("/api/v1/members/me").param("id","1")
                .header("Authorization","Bearer "+user2.getApiKey()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.id").value(user2.getId()))
                .andExpect(jsonPath("$.data.name").value(user2.getName()))
                .andExpect(jsonPath("$.data.password").doesNotExist())
                .andExpect(jsonPath("$.data.apiKey").doesNotExist());
    }
    @Test void me_cannot_use_query_key_as_authentication() throws Exception {
        var key=members.findByUsername("user1").orElseThrow().getApiKey();
        mvc.perform(get("/api/v1/members/me").param("apiKey",key))
                .andExpect(status().isUnauthorized())
                .andExpect(jsonPath("$.resultCode").value("401-1"));
    }
}
