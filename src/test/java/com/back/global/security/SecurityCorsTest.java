package com.back.global.security;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test")
class SecurityCorsTest {
    @Autowired MockMvc mvc;
    @Test void preflight_for_protected_admin_api_needs_no_credentials() throws Exception {
        var result=mvc.perform(options("/api/v1/adm/members").header("Origin","http://localhost:3000")
                .header("Access-Control-Request-Method","GET").header("Access-Control-Request-Headers","Authorization"))
                .andExpect(status().isOk()).andExpect(header().string("Access-Control-Allow-Origin","http://localhost:3000"))
                .andExpect(header().string("Access-Control-Allow-Credentials","true")).andReturn();
        assertNull(result.getHandler());
    }
    @Test void unlisted_origin_is_rejected() throws Exception {
        mvc.perform(options("/api/v1/adm/members").header("Origin","https://unlisted.example")
                .header("Access-Control-Request-Method","GET"))
                .andExpect(status().isForbidden()).andExpect(header().doesNotExist("Access-Control-Allow-Origin"));
    }
    @Test void allowed_origin_still_needs_authentication_and_can_read_error_body() throws Exception {
        mvc.perform(get("/api/v1/members/me").header("Origin","https://cdpn.io"))
                .andExpect(status().isUnauthorized()).andExpect(jsonPath("$.resultCode").value("401-1"))
                .andExpect(header().string("Access-Control-Allow-Origin","https://cdpn.io"));
    }
    @Test void valid_credentials_do_not_bypass_disallowed_origin() throws Exception {
        var result=mvc.perform(get("/api/v1/adm/members").header("Origin","https://unlisted.example")
                .header("Authorization","Bearer admin"))
                .andExpect(status().isForbidden()).andReturn();
        assertNull(result.getHandler());
    }
    @Test void method_outside_allowlist_is_rejected_at_preflight() throws Exception {
        mvc.perform(options("/api/v1/posts").header("Origin","http://localhost:3000")
                .header("Access-Control-Request-Method","TRACE"))
                .andExpect(status().isForbidden());
    }
}