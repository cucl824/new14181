package com.back.global.rq;

import com.back.domain.member.member.entity.Member;
import com.back.domain.member.member.service.MemberService;
import com.back.global.exception.ServiceException;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RqAuthenticationTest {
    private final MemberService members=mock(MemberService.class);
    private final MockHttpServletRequest request=new MockHttpServletRequest();
    private final Rq rq=new Rq(members,request,new org.springframework.mock.web.MockHttpServletResponse());

    void assertError(String resultCode) {
        ServiceException error=assertThrows(ServiceException.class,rq::getActor);
        assertEquals(resultCode,error.getRsData().resultCode());
    }
    @Test void missing_header_is_401_1(){assertError("401-1");verifyNoInteractions(members);}
    @Test void blank_header_is_401_1(){request.addHeader("Authorization","   ");assertError("401-1");verifyNoInteractions(members);}
    @Test void wrong_scheme_is_401_2(){request.addHeader("Authorization","Basic abc");assertError("401-2");verifyNoInteractions(members);}
    @Test void unknown_key_is_401_3(){request.addHeader("Authorization","Bearer missing-key");when(members.findByApiKey("missing-key")).thenReturn(Optional.empty());assertError("401-3");}
    @Test void valid_key_returns_authenticated_member(){
        Member member=new Member("user","1234","회원");
        request.addHeader("Authorization","Bearer demo-key");
        when(members.findByApiKey("demo-key")).thenReturn(Optional.of(member));
        assertSame(member,rq.getActor());
    }
    @Test void surrounding_key_whitespace_is_trimmed(){
        Member member=new Member("user","1234","회원");
        request.addHeader("Authorization","Bearer    demo-key   ");
        when(members.findByApiKey("demo-key")).thenReturn(Optional.of(member));
        assertSame(member,rq.getActor());
        verify(members).findByApiKey("demo-key");
    }
}
