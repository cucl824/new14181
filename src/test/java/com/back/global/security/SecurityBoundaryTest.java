package com.back.global.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test")
class SecurityBoundaryTest {
    @Autowired MockMvc mvc;
    @Test void default_chain_challenges_api_and_rejects_missing_csrf() throws Exception {
        mvc.perform(get("/api/v1/posts").accept(MediaType.APPLICATION_JSON)).andExpect(status().isUnauthorized());
        mvc.perform(post("/api/v1/members/login").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username":"user1","password":"1234"}
                        """))
                .andExpect(status().isForbidden());
    }
}
