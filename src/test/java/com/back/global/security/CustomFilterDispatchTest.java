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
        var error=assertThrows(com.back.global.exception.ServiceException.class,()->filter().doFilter(new MockHttpServletRequest("GET","/api/v1/posts"),response,(req,res)->count.incrementAndGet()));
        assertEquals("401-3",error.getRsData().resultCode());assertEquals(0,count.get());
    }

}
