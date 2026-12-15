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
    @Test void learning_chain_routes_requests_and_preserves_controller_authentication() throws Exception {
        mvc.perform(get("/api/v1/posts")).andExpect(status().isOk());
        mvc.perform(post("/api/v1/members/login").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"username":"user1","password":"1234"}
                        """))
                .andExpect(status().isOk());
        mvc.perform(post("/api/v1/posts").contentType(MediaType.APPLICATION_JSON)
                .content("""
                        {"title":"미인증 요청","content":"컨트롤러 인증은 그대로 작동해야 합니다."}
                        """))
                .andExpect(status().isUnauthorized());
    }
    @Test void admin_url_is_denied_before_controller_selection() throws Exception {
        var anonymous=mvc.perform(get("/api/v1/adm/members"))
                .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.resultCode").value("401-1")).andReturn();
        org.junit.jupiter.api.Assertions.assertNull(anonymous.getHandler());
        var member=mvc.perform(get("/api/v1/adm/members").header("Authorization","Bearer user1"))
                .andExpect(status().isForbidden()).andExpect(jsonPath("$.resultCode").value("403-1")).andReturn();
        org.junit.jupiter.api.Assertions.assertNull(member.getHandler());
        mvc.perform(get("/api/v1/adm/members").header("Authorization","Bearer admin"))
                .andExpect(status().isOk()).andExpect(handler().handlerType(com.back.domain.member.member.controller.ApiV1AdmMemberController.class));
    }
}