package com.back.domain.member.member.service;

import com.back.global.exception.ServiceException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest @ActiveProfiles("test") @Transactional
class PasswordStorageTest {
    @Autowired MemberService members;
    @Autowired PasswordEncoder encoder;
    @Test void join_stores_a_hash_and_login_checks_matches() {
        var member=members.join("bcrypt-check","same-pass","해시 검증");
        assertNotEquals("same-pass",member.getPassword());assertTrue(encoder.matches("same-pass",member.getPassword()));
        assertDoesNotThrow(()->members.checkPassword(member,"same-pass"));
        var e=assertThrows(ServiceException.class,()->members.checkPassword(member,"wrong-pass"));
        assertEquals("401-2",e.getRsData().resultCode());
    }
    @Test void equal_passwords_have_different_salted_hashes() {
        var a=members.join("bcrypt-a","same-pass","A 회원");var b=members.join("bcrypt-b","same-pass","B 회원");
        assertNotEquals(a.getPassword(),b.getPassword());assertTrue(encoder.matches("same-pass",a.getPassword()));assertTrue(encoder.matches("same-pass",b.getPassword()));
    }
    @Test void overlong_utf8_password_is_a_controlled_input_error() {
        var e=assertThrows(ServiceException.class,()->members.join("bcrypt-long","가".repeat(30),"길이 검증"));
        assertEquals("400-1",e.getRsData().resultCode());
    }
}
