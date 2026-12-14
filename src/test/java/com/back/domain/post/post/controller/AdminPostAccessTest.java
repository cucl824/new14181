package com.back.domain.post.post.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test")
class AdminPostAccessTest {
    @Autowired org.springframework.test.web.servlet.MockMvc mvc;
    @Test void statistics_require_authentication_and_admin_role() throws Exception {
        mvc.perform(get("/api/v1/adm/posts/count")).andExpect(status().isUnauthorized());
        mvc.perform(get("/api/v1/adm/posts/count").header("Authorization","Bearer user1")).andExpect(status().isForbidden());
    }
}
