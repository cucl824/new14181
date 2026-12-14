package com.back.domain.member.member.controller;

import com.back.domain.member.member.service.MemberService;
import com.back.standard.util.Ut;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import java.util.Map;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest @AutoConfigureMockMvc @ActiveProfiles("test") @Transactional
class LatestMemberProfileTest {
    @Autowired org.springframework.test.web.servlet.MockMvc mvc;
    @Autowired MemberService members;
    @Value("${custom.jwt.secretKey}") String secret;
    @Test void profile_uses_current_database_name_instead_of_token_snapshot() throws Exception {
        var member=members.findByUsername("user1").orElseThrow();
        String token=members.genAccessToken(member);
        member.setName("변경된 이름");
        mvc.perform(get("/api/v1/members/me").header("Authorization","Bearer user1 "+token))
                .andExpect(status().isOk()).andExpect(jsonPath("$.data.name").value("변경된 이름"));
    }
    @Test void missing_database_member_is_404_even_with_valid_signed_claims() throws Exception {
        String token=Ut.jwt.toString(secret,60,Map.of("id",999999,"username","removed","name","이전 이름"));
        mvc.perform(get("/api/v1/members/me").header("Authorization","Bearer user1 "+token))
                .andExpect(status().isNotFound()).andExpect(jsonPath("$.resultCode").value("404-1"));
    }
}
