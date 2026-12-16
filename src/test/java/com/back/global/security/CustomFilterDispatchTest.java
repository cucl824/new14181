package com.back.global.security;

import com.back.domain.member.member.service.MemberService;
import com.back.global.rq.Rq;
import jakarta.servlet.ServletException;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import java.util.concurrent.atomic.AtomicInteger;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class CustomFilterDispatchTest {
    private tools.jackson.databind.ObjectMapper previousMapper;
    @org.junit.jupiter.api.BeforeEach void configureUnitJson(){
        previousMapper=com.back.standard.util.Ut.json.objectMapper;
        com.back.standard.util.Ut.json.objectMapper=tools.jackson.databind.json.JsonMapper.builder().build();
    }
    @org.junit.jupiter.api.AfterEach void restoreUnitJson(){com.back.standard.util.Ut.json.objectMapper=previousMapper;}
    @org.junit.jupiter.api.AfterEach void clearSecurityContext(){org.springframework.security.core.context.SecurityContextHolder.clearContext();}
    private final MemberService members=mock(MemberService.class);
    private final Rq rq=mock(Rq.class);
    private CustomAuthenticationFilter filter(){return new CustomAuthenticationFilter(members,rq);}
    @Test void request_continues_to_the_next_chain_once() throws Exception {
        var count=new AtomicInteger();
        filter().doFilter(new MockHttpServletRequest("GET","/"),new MockHttpServletResponse(),(req,res)->count.incrementAndGet());
        assertEquals(1,count.get());
    }
    @Test void independent_requests_are_not_skipped_by_a_global_flag() throws Exception {
        var count=new AtomicInteger(); var filter=filter();
        for(int i=0;i<2;i++)filter.doFilter(new MockHttpServletRequest("GET","/"),new MockHttpServletResponse(),(req,res)->count.incrementAndGet());
        assertEquals(2,count.get());
    }
    @Test void downstream_servlet_exception_is_not_silently_swallowed() {
        assertThrows(ServletException.class,()->filter().doFilter(new MockHttpServletRequest("GET","/"),new MockHttpServletResponse(),(req,res)->{throw new ServletException("downstream-test");}));
    }

    @Test void anonymous_public_api_continues_without_member_lookup() throws Exception {
        when(rq.getHeader("Authorization","")).thenReturn("");
        when(rq.getCookieValue("apiKey","")).thenReturn("");
        when(rq.getCookieValue("accessToken","")).thenReturn("");
        var count=new AtomicInteger();
        filter().doFilter(new MockHttpServletRequest("GET","/api/v1/posts"),new MockHttpServletResponse(),(req,res)->count.incrementAndGet());
        assertEquals(1,count.get()); verifyNoInteractions(members);
    }

    @Test void invalid_key_stops_the_chain() throws Exception {
        when(rq.getHeader("Authorization","")).thenReturn("Bearer missing-key");
        when(members.findByApiKey("missing-key")).thenReturn(java.util.Optional.empty());
        var response=new MockHttpServletResponse();var count=new AtomicInteger();
        filter().doFilter(new MockHttpServletRequest("GET","/api/v1/posts"),response,(req,res)->count.incrementAndGet());
        assertEquals(401,response.getStatus());assertEquals(0,count.get());
    }

    @Test void invalid_key_writes_json_and_stops_before_controller() throws Exception {
        when(rq.getHeader("Authorization","")).thenReturn("Bearer missing-key");
        when(members.findByApiKey("missing-key")).thenReturn(java.util.Optional.empty());
        var response=new MockHttpServletResponse();var count=new AtomicInteger();
        filter().doFilter(new MockHttpServletRequest("GET","/api/v1/posts"),response,(req,res)->count.incrementAndGet());
        assertEquals(401,response.getStatus());assertEquals(0,count.get());
        var body=tools.jackson.databind.json.JsonMapper.builder().build().readValue(response.getContentAsString(),java.util.Map.class);
        assertEquals("401-3",body.get("resultCode"));
    }
    @Test void error_message_quotes_and_korean_are_encoded_as_valid_json() throws Exception {
        when(rq.getHeader("Authorization","")).thenReturn("Bearer missing-key");
        String message="인증 \"실패\"\n다시 확인";
        when(members.findByApiKey("missing-key")).thenThrow(new com.back.global.exception.ServiceException("401-3",message));
        var response=new MockHttpServletResponse();
        filter().doFilter(new MockHttpServletRequest("GET","/api/v1/posts"),response,(req,res)->fail("chain must stop"));
        var body=tools.jackson.databind.json.JsonMapper.builder().build().readValue(response.getContentAsString(),java.util.Map.class);
        assertEquals(message,body.get("msg"));assertEquals("UTF-8",response.getCharacterEncoding());
    }
    @Test void real_public_entry_points_skip_credential_parsing() throws Exception {
        var count=new AtomicInteger();var filter=filter();
        for(String uri:new String[]{"/api/v1/members","/api/v1/members/login"})
            filter.doFilter(new MockHttpServletRequest("POST",uri),new MockHttpServletResponse(),(req,res)->count.incrementAndGet());
        filter.doFilter(new MockHttpServletRequest("DELETE","/api/v1/members/logout"),new MockHttpServletResponse(),(req,res)->count.incrementAndGet());
        assertEquals(3,count.get());verifyNoInteractions(rq,members);
    }
    @Test void malformed_header_is_json_401_without_member_lookup() throws Exception {
        when(rq.getHeader("Authorization","")).thenReturn("Basic wrong");
        var response=new MockHttpServletResponse();
        filter().doFilter(new MockHttpServletRequest("GET","/api/v1/posts"),response,(req,res)->fail("chain must stop"));
        assertEquals(401,response.getStatus());verifyNoInteractions(members);
    }
    @Test void validated_member_is_registered_before_the_next_filter() throws Exception {
        org.springframework.security.core.context.SecurityContextHolder.clearContext();
        try {
            when(rq.getHeader("Authorization","")).thenReturn("Bearer demo-key");
            when(members.findByApiKey("demo-key")).thenReturn(java.util.Optional.of(new com.back.domain.member.member.entity.Member(3,"sample","회원")));
            filter().doFilter(new MockHttpServletRequest("GET","/api/v1/posts"),new MockHttpServletResponse(),(req,res)->{});
            var auth=org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication(); assertNotNull(auth); assertTrue(auth.isAuthenticated()); assertEquals("sample",auth.getName());
            var principal=assertInstanceOf(SecurityUser.class,auth.getPrincipal()); assertEquals(3,principal.getId()); assertEquals("회원",principal.getName()); assertEquals("",principal.getPassword());
        } finally {org.springframework.security.core.context.SecurityContextHolder.clearContext();}
    }

    @org.junit.jupiter.params.ParameterizedTest
    @org.junit.jupiter.params.provider.ValueSource(strings={"admin","system","user1"})
    void only_admin_usernames_receive_the_admin_role(String username) throws Exception {
        when(rq.getHeader("Authorization","")).thenReturn("Bearer role-key");
        when(members.findByApiKey("role-key")).thenReturn(java.util.Optional.of(new com.back.domain.member.member.entity.Member(3,username,"권한 확인")));
        filter().doFilter(new MockHttpServletRequest("GET","/api/v1/posts"),new MockHttpServletResponse(),(req,res)->{
            var auth=org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication();
            assertTrue(auth.isAuthenticated());
            assertEquals(!username.equals("user1"),auth.getAuthorities().stream().anyMatch(a->a.getAuthority().equals("ROLE_ADMIN")));
        });
    }
}