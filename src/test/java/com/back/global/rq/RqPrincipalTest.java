package com.back.global.rq;

import com.back.global.security.SecurityUser;
import org.junit.jupiter.api.*;
import org.springframework.security.authentication.*;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.mock.web.*;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class RqPrincipalTest {
    private final Rq rq=new Rq(new MockHttpServletRequest(),new MockHttpServletResponse());
    @BeforeEach @AfterEach void clear(){SecurityContextHolder.clearContext();}
    @Test void empty_context_has_no_actor(){assertNull(rq.getActor());}
    @Test void anonymous_principal_is_not_a_member(){
        SecurityContextHolder.getContext().setAuthentication(new AnonymousAuthenticationToken("test","anonymousUser",List.of(new org.springframework.security.core.authority.SimpleGrantedAuthority("ROLE_ANONYMOUS"))));
        assertNull(rq.getActor());
    }
    @Test void principal_restores_identity_without_credentials(){
        var user=new SecurityUser(7,"sample","회원",List.of());
        SecurityContextHolder.getContext().setAuthentication(new UsernamePasswordAuthenticationToken(user,"",user.getAuthorities()));
        var first=rq.getActor();var second=rq.getActor();
        assertEquals(7,first.getId());assertEquals("sample",first.getUsername());assertEquals("회원",first.getName());
        assertNull(first.getApiKey());assertNull(first.getPassword());assertNotSame(first,second);assertEquals(first,second);
    }
}