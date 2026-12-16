package com.back.global.rq;

import com.back.domain.member.member.entity.Member;
import com.back.domain.member.member.service.MemberService;
import com.back.global.security.CustomAuthenticationFilter;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.security.core.context.SecurityContextHolder;
import java.util.concurrent.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest @ActiveProfiles("test")
class RqScopeTest {
    @Autowired ApplicationContext context;
    @Autowired MemberService members;
    @Autowired CustomAuthenticationFilter filter;
    @Test void shared_proxy_uses_a_separate_actor_for_each_request() throws Exception {
        Rq rq=context.getBean(Rq.class);
        assertNotEquals(inRequest(rq,"user1",null),inRequest(rq,"user2",null));
        assertSame(rq,context.getBean(Rq.class));
    }
    @Test void overlapping_requests_do_not_share_the_authenticated_member() throws Exception {
        Rq rq=context.getBean(Rq.class);var barrier=new CyclicBarrier(2);
        try(var executor=Executors.newFixedThreadPool(2)) {
            var first=executor.submit(()->inRequest(rq,"user1",barrier));
            var second=executor.submit(()->inRequest(rq,"user2",barrier));
            assertNotEquals(first.get(15,TimeUnit.SECONDS),second.get(15,TimeUnit.SECONDS));
        }
    }
    private int inRequest(Rq rq,String username,CyclicBarrier barrier) throws Exception {
        var member=members.findByUsername(username).orElseThrow();
        var request=new MockHttpServletRequest("GET","/api/v1/members/me");
        request.addHeader("Authorization","Bearer "+member.getApiKey());
        var response=new MockHttpServletResponse();
        var previous=RequestContextHolder.getRequestAttributes();
        var current=new ServletRequestAttributes(request,response);
        RequestContextHolder.setRequestAttributes(current);
        try {
            assertNull(rq.getActor(),"new request must start without the previous actor");
            filter.doFilter(request,response,(req,res)->{
                if(barrier!=null)try{barrier.await(10,TimeUnit.SECONDS);}catch(Exception e){throw new AssertionError(e);}
                Member actor=rq.getActor();assertEquals(member.getId(),actor.getId());
                assertNotSame(actor,rq.getActor(),"each call restores a new snapshot from the same principal");
                assertEquals(actor.getId(),rq.getActor().getId());
            });
            assertEquals(200,response.getStatus());return rq.getActor().getId();
        } finally {
            SecurityContextHolder.clearContext();current.requestCompleted();
            if(previous==null)RequestContextHolder.resetRequestAttributes();else RequestContextHolder.setRequestAttributes(previous);
        }
    }
}