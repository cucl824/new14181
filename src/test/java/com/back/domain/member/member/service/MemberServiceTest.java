package com.back.domain.member.member.service;

import com.back.domain.member.member.entity.Member;
import com.back.domain.member.member.repository.MemberRepository;
import com.back.global.exception.ServiceException;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class MemberServiceTest {
    @Test
    void duplicate_username_is_rejected_even_without_a_controller() {
        MemberRepository repository = mock(MemberRepository.class);
        MemberService service = new MemberService(mock(AuthTokenService.class), mock(org.springframework.security.crypto.password.PasswordEncoder.class), repository);
        when(repository.findByUsername("user1"))
                .thenReturn(Optional.of(new Member("user1", "1234", "기존회원")));

        ServiceException error = assertThrows(ServiceException.class,
                () -> service.join("user1", "5678", "새회원"));

        assertEquals("409-1", error.getRsData().resultCode());
        verify(repository, never()).save(any(Member.class));
    }
}
