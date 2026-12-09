package com.back.global.rq;

import com.back.domain.member.member.service.MemberService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import java.util.concurrent.*;
import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest @ActiveProfiles("test")
class RqScopeTest {
    @Autowired ApplicationContext context;
    @Autowired MemberService members;
    @Test void singleton_rq_uses_the_current_requests_member() {
        Rq rq=context.getBean(Rq.class);
        int first=inRequest(rq,"user1");
        int second=inRequest(rq,"user2");
        assertNotEquals(first,second);
        assertSame(rq,context.getBean(Rq.class));
    }
    @Test void concurrent_requests_do_not_share_the_authenticated_member() throws Exception {
        Rq rq=context.getBean(Rq.class);
        try(var executor=Executors.newFixedThreadPool(2)) {
            Future<Integer> first=executor.submit(()->inRequest(rq,"user1"));
            Future<Integer> second=executor.submit(()->inRequest(rq,"user2"));
            assertNotEquals(first.get(10,TimeUnit.SECONDS),second.get(10,TimeUnit.SECONDS));
        }
    }
    private int inRequest(Rq rq,String username) {
        var member=members.findByUsername(username).orElseThrow();
        var request=new MockHttpServletRequest();
        request.addHeader("Authorization","Bearer "+member.getApiKey());
        RequestAttributes previous=RequestContextHolder.getRequestAttributes();
        var current=new ServletRequestAttributes(request);
        RequestContextHolder.setRequestAttributes(current);
        try {
            assertEquals(member.getId(),rq.getActor().getId());
            return rq.getActor().getId();
        } finally {
            current.requestCompleted();
            if(previous==null)RequestContextHolder.resetRequestAttributes();
            else RequestContextHolder.setRequestAttributes(previous);
        }
    }
}
