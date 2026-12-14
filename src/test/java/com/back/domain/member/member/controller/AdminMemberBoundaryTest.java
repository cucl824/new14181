package com.back.domain.member.member.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") @Transactional
class AdminMemberBoundaryTest {
    @Autowired org.springframework.test.web.servlet.MockMvc mvc;
    @Test void member_list_never_returns_passwords_or_api_keys() throws Exception {
        mvc.perform(get("/api/v1/adm/members").header("Authorization","Bearer admin"))
                .andExpect(status().isOk()).andExpect(jsonPath("$[0].username").exists())
                .andExpect(jsonPath("$[0].password").doesNotExist()).andExpect(jsonPath("$[0].apiKey").doesNotExist());
    }

    @Test void unknown_member_id_is_a_json_404() throws Exception {
        mvc.perform(get("/api/v1/adm/members/999999").header("Authorization","Bearer admin"))
                .andExpect(status().isNotFound()).andExpect(jsonPath("$.resultCode").value("404-1"));
    }

    @Test void anonymous_member_list_request_requires_authentication() throws Exception {
        mvc.perform(get("/api/v1/adm/members"))
                .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.resultCode").value("401-1"));
    }
}
