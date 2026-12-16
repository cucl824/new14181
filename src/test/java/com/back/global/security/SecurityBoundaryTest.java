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
    @Test void public_reads_and_login_remain_accessible() throws Exception {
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
    @Test void anonymous_write_and_profile_are_stopped_before_controller() throws Exception {
        var write=mvc.perform(post("/api/v1/posts").contentType(MediaType.APPLICATION_JSON).content("{}"))
                .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.resultCode").value("401-1")).andReturn();
        org.junit.jupiter.api.Assertions.assertNull(write.getHandler());
        var profile=mvc.perform(get("/api/v1/members/me"))
                .andExpect(status().isUnauthorized()).andReturn();
        org.junit.jupiter.api.Assertions.assertNull(profile.getHandler());
    }
    @Test void post_detail_is_public_after_the_lecture121_revert() throws Exception {
        mvc.perform(get("/api/v1/posts/1"))
                .andExpect(status().isOk()).andExpect(handler().methodName("getItem"));
    }
    @Test void authenticated_request_does_not_authenticate_the_next_request() throws Exception {
        mvc.perform(get("/api/v1/adm/members").header("Authorization","Bearer admin")).andExpect(status().isOk());
        mvc.perform(get("/api/v1/adm/members")).andExpect(status().isUnauthorized());
        org.junit.jupiter.api.Assertions.assertNull(org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication());
    }
    @Test void api_security_does_not_generate_a_form_login_or_redirect() throws Exception {
        mvc.perform(get("/login")).andExpect(status().isNotFound());
        mvc.perform(get("/logout")).andExpect(status().isNotFound());
        mvc.perform(get("/api/v1/members/me"))
                .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.resultCode").value("401-1"))
                .andExpect(header().doesNotExist("Location")).andExpect(header().doesNotExist("WWW-Authenticate"));
        mvc.perform(delete("/api/v1/members/logout")).andExpect(status().isOk());
    }
}