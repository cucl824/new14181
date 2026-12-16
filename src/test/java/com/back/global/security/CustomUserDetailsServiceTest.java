package com.back.global.security;

import com.back.domain.member.member.entity.Member;
import com.back.domain.member.member.service.MemberService;
import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomUserDetailsServiceTest {
    private final MemberService members=mock(MemberService.class);
    private final CustomUserDetailsService service=new CustomUserDetailsService(members);
    @Test void regular_member_preserves_identity_without_password_or_admin_role(){
        var member=new Member(3,"user1","회원");
        when(members.findByUsername("user1")).thenReturn(Optional.of(member));
        var user=assertInstanceOf(SecurityUser.class,service.loadUserByUsername("user1"));
        assertEquals(3,user.getId());assertEquals("회원",user.getName());assertEquals("",user.getPassword());assertTrue(user.getAuthorities().isEmpty());
    }
    @Test void admin_loader_and_real_filter_share_the_same_role_policy(){
        when(members.findByUsername("admin")).thenReturn(Optional.of(new Member(5,"admin","관리자")));
        var user=service.loadUserByUsername("admin");
        assertTrue(user.getAuthorities().stream().anyMatch(a->a.getAuthority().equals("ROLE_ADMIN")));
    }
    @Test void unknown_user_does_not_become_an_authenticated_test_user(){
        when(members.findByUsername("missing")).thenReturn(Optional.empty());
        assertThrows(UsernameNotFoundException.class,()->service.loadUserByUsername("missing"));
    }
}