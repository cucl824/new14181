package com.back.standard.util;

import io.jsonwebtoken.Jwts;
import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class JwtVerificationTest {
    private static final String SECRET="abcdefghijklmnopqrstuvwxyz1234567890abcdefghijklmnopqrstuvwxyz1234567890";
    private String token(int seconds) { return Ut.jwt.toString(SECRET,seconds,Map.of("id",1,"username","sample")); }
    @Test void valid_signed_token_is_accepted() { assertTrue(Ut.jwt.isValid(SECRET,token(60))); }
    @Test void changed_payload_is_rejected() {
        String[] parts=token(60).split("\\.");
        parts[1]=Base64.getUrlEncoder().withoutPadding().encodeToString("{\"id\":999}".getBytes(StandardCharsets.UTF_8));
        assertFalse(Ut.jwt.isValid(SECRET,String.join(".",parts)));
    }
    @Test void other_signing_key_is_rejected() {
        assertFalse(Ut.jwt.isValid("different-local-secret-0123456789abcdefghijklmnopqrstuvwxyz0123456789",token(60)));
    }
    @Test void expired_token_is_rejected_without_sleeping() { assertFalse(Ut.jwt.isValid(SECRET,token(-30))); }
    @Test void malformed_or_unsigned_tokens_are_rejected() {
        for(String text:new String[]{null,"","not.jwt","a.b.c",Jwts.builder().claims(Map.of("id",1)).compact()})
            assertFalse(Ut.jwt.isValid(SECRET,text));
    }
    @Test void verified_payload_includes_claims_and_times() {
        var payload=Ut.jwt.payload(SECRET,token(60));
        assertNotNull(payload); assertEquals(1,payload.get("id"));
        assertEquals("sample",payload.get("username"));
        assertTrue(payload.containsKey("iat")); assertTrue(payload.containsKey("exp"));
    }
    @Test void invalid_signature_or_expiration_does_not_expose_payload() {
        assertNull(Ut.jwt.payload(SECRET,token(-30)));
        assertNull(Ut.jwt.payload(SECRET,"broken-token"));
        assertNull(Ut.jwt.payload("different-local-secret-0123456789abcdefghijklmnopqrstuvwxyz0123456789",token(60)));
    }

}
