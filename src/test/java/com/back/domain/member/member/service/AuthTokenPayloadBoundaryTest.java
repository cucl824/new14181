package com.back.domain.member.member.service;

import com.back.standard.util.Ut;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest @ActiveProfiles("test") @Transactional
class AuthTokenPayloadBoundaryTest {
    @Autowired AuthTokenService tokens;
    @Autowired MemberService members;
    @Value("${custom.jwt.secretKey:abcdefghijklmnopqrstuvwxyz1234567890abcdefghijklmnopqrstuvwxyz1234567890}") String secret;
    @Test void member_token_exposes_only_the_selected_member_claims() {
        var member=members.findByUsername("user1").orElseThrow();
        var payload=tokens.payload(tokens.genAccessToken(member));
        assertEquals(Map.of("id",member.getId(),"username",member.getUsername(),"name",member.getName()),payload);
        assertFalse(payload.containsKey("password")); assertFalse(payload.containsKey("apiKey"));
    }
    @Test void missing_member_claims_are_rejected_instead_of_throwing() {
        assertNull(tokens.payload(Ut.jwt.toString(secret,60,Map.of("name","other-purpose"))));
    }
    @Test void wrong_member_claim_types_are_rejected() {
        assertNull(tokens.payload(Ut.jwt.toString(secret,60,Map.of("id","1","username","sample","name","회원"))));
        assertNull(tokens.payload(Ut.jwt.toString(secret,60,Map.of("id",1,"username",23,"name","회원"))));
    }
    @Test void invalid_member_id_or_blank_username_is_rejected() {
        for(Number id:new Number[]{0,-1,2147483648L,1.5})
            assertNull(tokens.payload(Ut.jwt.toString(secret,60,Map.of("id",id,"username","sample","name","회원"))));
        assertNull(tokens.payload(Ut.jwt.toString(secret,60,Map.of("id",1,"username","   ","name","회원"))));
    }
    @Test void expired_or_broken_token_has_no_member_payload() {
        assertNull(tokens.payload(Ut.jwt.toString(secret,-30,Map.of("id",1,"username","sample","name","회원"))));
        assertNull(tokens.payload("not-a-jwt"));
    }

    @Test void name_claim_is_required_and_must_be_a_nonblank_string() {
        assertNull(tokens.payload(Ut.jwt.toString(secret,60,Map.of("id",1,"username","sample"))));
        for(Object name:new Object[]{23,"   "})
            assertNull(tokens.payload(Ut.jwt.toString(secret,60,Map.of("id",1,"username","sample","name",name))));
    }
}
