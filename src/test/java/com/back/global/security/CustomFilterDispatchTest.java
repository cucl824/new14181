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
    private CustomAuthenticationFilter filter(){return new CustomAuthenticationFilter();}
    @Test void request_continues_to_the_next_chain_once() throws Exception {
        var count=new AtomicInteger();
        filter().doFilter(new MockHttpServletRequest("GET","/"),new MockHttpServletResponse(),(req,res)->count.incrementAndGet());
        assertEquals(1,count.get());
    }
}
