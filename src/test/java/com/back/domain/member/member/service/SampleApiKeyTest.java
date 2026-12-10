package com.back.domain.member.member.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest @ActiveProfiles("test") @Transactional
class SampleApiKeyTest {
    @Autowired MemberService members;
    @Test void sample_members_have_predictable_local_keys() {
        for(String username:new String[]{"system","admin","user1","user2","user3"}) {
            var member=members.findByUsername(username).orElseThrow();
            assertEquals(username,member.getApiKey());
        }
    }
    @Test void newly_joined_member_still_receives_random_uuid_key() {
        var member=members.join("new-key-check","1234","새 회원");
        assertDoesNotThrow(()->UUID.fromString(member.getApiKey()));
        assertNotEquals(member.getUsername(),member.getApiKey());
    }
}
