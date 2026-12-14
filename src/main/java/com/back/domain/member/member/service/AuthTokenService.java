package com.back.domain.member.member.service;

import com.back.domain.member.member.entity.Member;
import com.back.standard.util.Ut;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import java.util.Map;

@Service
public class AuthTokenService {
    @Value("${custom.accessToken.expirationSeconds}") private int expireSeconds;
    @Value("${custom.jwt.secretKey}") private String secret;
    String genAccessToken(Member member) {
        return Ut.jwt.toString(secret,expireSeconds,Map.of("id",member.getId(),"username",member.getUsername(),"name",member.getName()));
    }
    Map<String,Object> payload(String accessToken) {
        var claims=Ut.jwt.payload(secret,accessToken);
        if(claims==null) return null;
        Object rawId=claims.get("id"),rawUsername=claims.get("username"),rawName=claims.get("name");
        if(!(rawId instanceof Number number)||!(rawUsername instanceof String username)||username.isBlank()
                ||!(rawName instanceof String name)||name.isBlank()) return null;
        long id=number.longValue();
        if(id<1||id>Integer.MAX_VALUE||number.doubleValue()!=id) return null;
        return Map.of("id",(int)id,"username",username,"name",name);
    }
}
