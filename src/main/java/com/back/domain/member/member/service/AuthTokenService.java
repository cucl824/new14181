package com.back.domain.member.member.service;

import com.back.domain.member.member.entity.Member;
import com.back.standard.util.Ut;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AuthTokenService {
    @Value("${custom.accessToken.expirationSeconds}")
    private int expireSeconds;

    @Value("${custom.jwt.secretKey}")
    private String secret;

    public String genAccessToken(Member member) {
        long id = member.getId();
        String username = member.getUsername();

        return Ut.jwt.toString(
                secret,
                expireSeconds,
                Map.of("id", id, "username", username)
        );
    }

    public Map<String, Object> payload(String accessToken) {
        Map<String, Object> parsedPayload = Ut.jwt.payload(secret, accessToken);

        if (parsedPayload == null) return null;

        Object rawId = parsedPayload.get("id");
        Object rawUsername = parsedPayload.get("username");
        if (!(rawId instanceof Number number)
                || !(rawUsername instanceof String username) || username.isBlank()) return null;
        long id = number.longValue();
        if (id < 1 || id > Integer.MAX_VALUE || number.doubleValue() != id) return null;

        return Map.of("id", (int) id, "username", username);
    }
}
