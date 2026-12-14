package com.back.domain.member.member.service;

import com.back.domain.member.member.entity.Member;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.util.ReflectionTestUtils;
import java.nio.charset.StandardCharsets;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest @ActiveProfiles("test")
class AuthTokenGenerationContractTest {
    @Autowired AuthTokenService tokens;
    @Value("${custom.jwt.secretKey:abcdefghijklmnopqrstuvwxyz1234567890abcdefghijklmnopqrstuvwxyz1234567890}") String secret;
    @Value("${custom.accessToken.expirationSeconds:31536000}") int seconds;
    @Test void generated_member_token_has_selected_claims_and_configured_lifetime() {
        var member=new Member("claim-user","private-test-password","테스트 회원");
        ReflectionTestUtils.setField(member,"id",42);
        var claims=Jwts.parser().verifyWith(Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)))
                .build().parseSignedClaims(tokens.genAccessToken(member)).getPayload();
        assertEquals(42,((Number)claims.get("id")).intValue()); assertEquals("claim-user",claims.get("username"));
        assertEquals("테스트 회원",claims.get("name"));
        assertFalse(claims.containsKey("password")); assertFalse(claims.containsKey("apiKey"));
        assertEquals(1000L*seconds,claims.getExpiration().getTime()-claims.getIssuedAt().getTime());
    }
}
