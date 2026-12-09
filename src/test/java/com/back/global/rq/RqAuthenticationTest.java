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
    @Test void valid_cookie_authenticates_without_header() {
        Member member=new Member("cookie-user","1234","쿠키 회원");
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey","cookie-key"));
        when(members.findByApiKey("cookie-key")).thenReturn(Optional.of(member));
        assertSame(member,rq.getActor());
    }
    @Test void blank_header_falls_back_to_cookie() {
        Member member=new Member("cookie-user","1234","쿠키 회원");
        request.addHeader("Authorization","   ");
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey","cookie-key"));
        when(members.findByApiKey("cookie-key")).thenReturn(Optional.of(member));
        assertSame(member,rq.getActor());
    }
    @Test void nonblank_header_wins_over_different_cookie() {
        Member member=new Member("header-user","1234","헤더 회원");
        request.addHeader("Authorization","Bearer header-key");
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey","cookie-key"));
        when(members.findByApiKey("header-key")).thenReturn(Optional.of(member));
        assertSame(member,rq.getActor());
        verify(members,never()).findByApiKey("cookie-key");
    }
    @Test void malformed_header_does_not_fall_back_to_valid_cookie() {
        request.addHeader("Authorization","Basic invalid");
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey","cookie-key"));
        assertError("401-2"); verifyNoInteractions(members);
    }
    @Test void unknown_header_key_does_not_fall_back_to_valid_cookie() {
        request.addHeader("Authorization","Bearer missing-key");
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey","cookie-key"));
        when(members.findByApiKey("missing-key")).thenReturn(Optional.empty());
        assertError("401-3"); verify(members,never()).findByApiKey("cookie-key");
    }
    @Test void empty_bearer_does_not_fall_back_to_cookie() {
        request.addHeader("Authorization","Bearer ");
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey","cookie-key"));
        assertError("401-1"); verifyNoInteractions(members);
    }
    @Test void empty_cookie_array_is_401_1() {
        request.setCookies(new jakarta.servlet.http.Cookie[0]);
        assertError("401-1"); verifyNoInteractions(members);
    }
    @Test void unrelated_cookie_is_not_a_credential() {
        request.setCookies(new jakarta.servlet.http.Cookie("other","not-an-api-key"));
        assertError("401-1"); verifyNoInteractions(members);
    }
    @Test void null_cookie_value_is_401_instead_of_null_pointer() {
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey",null));
        assertError("401-1"); verifyNoInteractions(members);
    }
    @Test void blank_cookie_value_is_401_1() {
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey","   "));
        assertError("401-1"); verifyNoInteractions(members);
    }
    @Test void blank_cookie_is_skipped_before_valid_same_name_cookie() {
        Member member=new Member("cookie-user","1234","쿠키 회원");
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey",""),new jakarta.servlet.http.Cookie("apiKey","cookie-key"));
        when(members.findByApiKey("cookie-key")).thenReturn(Optional.of(member));
        assertSame(member,rq.getActor());
    }
}
