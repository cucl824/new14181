package com.back.global.security;

import com.back.global.rq.Rq;

import com.back.domain.member.member.entity.Member;
import com.back.domain.member.member.service.MemberService;
import com.back.global.exception.ServiceException;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FilterCredentialParsingTest {
    private tools.jackson.databind.ObjectMapper previousMapper;
    @org.junit.jupiter.api.BeforeEach void configureUnitJson(){
        previousMapper=com.back.standard.util.Ut.json.objectMapper;
        com.back.standard.util.Ut.json.objectMapper=tools.jackson.databind.json.JsonMapper.builder().build();
    }
    @org.junit.jupiter.api.AfterEach void restoreUnitJson(){com.back.standard.util.Ut.json.objectMapper=previousMapper;}
    @org.junit.jupiter.api.AfterEach void clearContext(){org.springframework.security.core.context.SecurityContextHolder.clearContext();}
    private Member authenticate() {
        request.setMethod("GET"); request.setRequestURI("/api/v1/members/me");
        var response=new org.springframework.mock.web.MockHttpServletResponse();
        try {new CustomAuthenticationFilter(members,rq).doFilter(request,response,(req,res)->{});}
        catch(Exception e){throw new AssertionError("Filter execution failed",e);}
        if(response.getStatus()>=400){
            var body=tools.jackson.databind.json.JsonMapper.builder().build().readValue(response.getContentAsByteArray(),java.util.Map.class);
            throw new ServiceException((String)body.get("resultCode"),(String)body.get("msg"));
        }
        return rq.getActor();
    }

    private final MemberService members=mock(MemberService.class);
    private final MockHttpServletRequest request=new MockHttpServletRequest();
    private final Rq rq=new Rq(request,new org.springframework.mock.web.MockHttpServletResponse());

    void assertAnonymous() { assertNull(authenticate()); }
    void assertError(String resultCode) {
        ServiceException error=assertThrows(ServiceException.class,this::authenticate);
        assertEquals(resultCode,error.getRsData().resultCode());
    }
    @Test void missing_header_delegates_without_an_actor(){assertAnonymous();verifyNoInteractions(members);}
    @Test void blank_header_delegates_without_an_actor(){request.addHeader("Authorization","   ");assertAnonymous();verifyNoInteractions(members);}
    @Test void wrong_scheme_is_401_2(){request.addHeader("Authorization","Basic abc");assertError("401-2");verifyNoInteractions(members);}
    @Test void unknown_key_is_401_3(){request.addHeader("Authorization","Bearer missing-key");when(members.findByApiKey("missing-key")).thenReturn(Optional.empty());assertError("401-3");}
    @Test void valid_key_returns_authenticated_member(){
        Member member=new Member("user","1234","회원");
        request.addHeader("Authorization","Bearer demo-key");
        when(members.findByApiKey("demo-key")).thenReturn(Optional.of(member));
        assertEquals(member.getUsername(),authenticate().getUsername());
    }
    @Test void surrounding_key_whitespace_is_trimmed(){
        Member member=new Member("user","1234","회원");
        request.addHeader("Authorization","Bearer    demo-key   ");
        when(members.findByApiKey("demo-key")).thenReturn(Optional.of(member));
        assertEquals(member.getUsername(),authenticate().getUsername());
        verify(members).findByApiKey("demo-key");
    }
    @Test void valid_cookie_authenticates_without_header() {
        Member member=new Member("cookie-user","1234","쿠키 회원");
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey","cookie-key"));
        when(members.findByApiKey("cookie-key")).thenReturn(Optional.of(member));
        assertEquals(member.getUsername(),authenticate().getUsername());
    }
    @Test void blank_header_falls_back_to_cookie() {
        Member member=new Member("cookie-user","1234","쿠키 회원");
        request.addHeader("Authorization","   ");
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey","cookie-key"));
        when(members.findByApiKey("cookie-key")).thenReturn(Optional.of(member));
        assertEquals(member.getUsername(),authenticate().getUsername());
    }
    @Test void nonblank_header_wins_over_different_cookie() {
        Member member=new Member("header-user","1234","헤더 회원");
        request.addHeader("Authorization","Bearer header-key");
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey","cookie-key"));
        when(members.findByApiKey("header-key")).thenReturn(Optional.of(member));
        assertEquals(member.getUsername(),authenticate().getUsername());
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
        assertAnonymous(); verifyNoInteractions(members);
    }
    @Test void empty_cookie_array_delegates_without_an_actor() {
        request.setCookies(new jakarta.servlet.http.Cookie[0]);
        assertAnonymous(); verifyNoInteractions(members);
    }
    @Test void unrelated_cookie_is_not_a_credential() {
        request.setCookies(new jakarta.servlet.http.Cookie("other","not-an-api-key"));
        assertAnonymous(); verifyNoInteractions(members);
    }
    @Test void null_cookie_value_delegates_without_null_pointer() {
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey",null));
        assertAnonymous(); verifyNoInteractions(members);
    }
    @Test void blank_cookie_value_delegates_without_an_actor() {
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey","   "));
        assertAnonymous(); verifyNoInteractions(members);
    }
    @Test void blank_cookie_is_skipped_before_valid_same_name_cookie() {
        Member member=new Member("cookie-user","1234","쿠키 회원");
        request.setCookies(new jakarta.servlet.http.Cookie("apiKey",""),new jakarta.servlet.http.Cookie("apiKey","cookie-key"));
        when(members.findByApiKey("cookie-key")).thenReturn(Optional.of(member));
        assertEquals(member.getUsername(),authenticate().getUsername());
    }
}
