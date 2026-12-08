package com.back.global.rq;

import org.junit.jupiter.api.Test;
import org.springframework.aop.scope.ScopedObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.web.context.request.RequestAttributes;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest @ActiveProfiles("test")
class RqScopeTest {
    @Autowired ApplicationContext context;

    @Test
    void same_request_reuses_target_and_different_request_gets_a_new_target() {
        Rq proxy = context.getBean(Rq.class);
        assertInstanceOf(ScopedObject.class,proxy);
        Object first = targetWithinOneRequest((ScopedObject)proxy);
        Object second = targetWithinOneRequest((ScopedObject)proxy);
        assertNotSame(first,second);
        assertSame(proxy,context.getBean(Rq.class));
    }

    private Object targetWithinOneRequest(ScopedObject proxy) {
        RequestAttributes previous = RequestContextHolder.getRequestAttributes();
        ServletRequestAttributes current = new ServletRequestAttributes(new MockHttpServletRequest());
        RequestContextHolder.setRequestAttributes(current);
        try {
            Object target = proxy.getTargetObject();
            assertSame(target,proxy.getTargetObject());
            return target;
        } finally {
            current.requestCompleted();
            if(previous==null) RequestContextHolder.resetRequestAttributes();
            else RequestContextHolder.setRequestAttributes(previous);
        }
    }
}
