package com.back.domain.member.member.service;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.junit.jupiter.api.Test;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;

class JwtEncodingTest {
    @Test void signed_jwt_payload_is_readable_without_the_signing_key() {
        var key=Keys.hmacShaKeyFor("local-demo-only-0123456789abcdefghijklmnopqrstuvwxyz0123456789abcd".getBytes(StandardCharsets.UTF_8));
        String token=Jwts.builder().claims(Map.of("name","Paul","age",23)).signWith(key).compact();
        String[] segments=token.split("\\."); assertEquals(3,segments.length);
        String json=new String(Base64.getUrlDecoder().decode(segments[1]),StandardCharsets.UTF_8);
        assertTrue(json.contains("Paul")); assertTrue(json.contains("23"));
        // 읽을 수 있음은 검증 성공을 뜻하지 않습니다. 여기서는 암호화가 아님을 관찰합니다.
    }
}
