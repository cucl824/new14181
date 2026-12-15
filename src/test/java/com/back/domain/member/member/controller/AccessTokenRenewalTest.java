package com.back.domain.member.member.controller;

import com.back.domain.member.member.service.MemberService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") @Transactional
class AccessTokenRenewalTest {
    @Autowired org.springframework.test.web.servlet.MockMvc mvc;
    @Autowired MemberService members;
    @org.springframework.beans.factory.annotation.Value("${custom.jwt.secretKey}") String secret;
    private void assertRenewed(String token) throws Exception {
        var response=mvc.perform(get("/api/v1/members/me").header("Authorization","Bearer user1 "+token))
                .andExpect(status().isOk()).andReturn().getResponse();
        String renewed=response.getHeader("Authorization"); assertNotNull(renewed);
        assertEquals(1L,Arrays.stream(response.getCookies()).filter(c->c.getName().equals("accessToken")).count(),"filter must renew only once per request");
        var cookie=Arrays.stream(response.getCookies()).filter(c->c.getName().equals("accessToken")).reduce((a,b)->b).orElseThrow();
        assertEquals(renewed,cookie.getValue()); assertTrue(cookie.isHttpOnly()); assertEquals("/",cookie.getPath());
        assertEquals(members.findByUsername("user1").orElseThrow().getId(),members.payload(renewed).get("id"));
    }
    @Test void broken_token_with_valid_api_key_is_replaced() throws Exception { assertRenewed("broken-token"); }
    @Test void valid_token_is_not_replaced() throws Exception {
        String token=members.genAccessToken(members.findByUsername("user1").orElseThrow());
        var response=mvc.perform(get("/api/v1/members/me").header("Authorization","Bearer user1 "+token))
                .andExpect(status().isOk()).andReturn().getResponse();
        assertNull(response.getHeader("Authorization"));
    }
    @Test void api_key_only_does_not_trigger_this_renewal_branch() throws Exception {
        var response=mvc.perform(get("/api/v1/members/me").header("Authorization","Bearer user1"))
                .andExpect(status().isOk()).andReturn().getResponse();
        assertNull(response.getHeader("Authorization"));
    }
    @Test void expired_token_is_renewed_without_waiting() throws Exception {
        var member=members.findByUsername("user1").orElseThrow();
        String expired=com.back.standard.util.Ut.jwt.toString(secret,-30,java.util.Map.of("id",member.getId(),"username",member.getUsername(),"name",member.getName()));
        assertRenewed(expired);
    }
    @Test void expired_token_and_invalid_api_key_do_not_issue_a_token() throws Exception {
        String expired=com.back.standard.util.Ut.jwt.toString(secret,-30,java.util.Map.of("id",3,"username","user1","name","유저1"));
        var response=mvc.perform(get("/api/v1/members/me").header("Authorization","Bearer missing-key "+expired))
                .andExpect(status().isUnauthorized()).andReturn().getResponse();
        assertNull(response.getHeader("Authorization")); assertNull(response.getCookie("accessToken"));
    }

}
