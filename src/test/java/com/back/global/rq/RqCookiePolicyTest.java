package com.back.global.rq;

import com.back.domain.member.member.service.MemberService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RqCookiePolicyTest {
    private final MockHttpServletResponse response=new MockHttpServletResponse();
    private final Rq rq=new Rq(mock(MemberService.class),new MockHttpServletRequest(),response);
    @ParameterizedTest @NullAndEmptySource @ValueSource(strings={"   "})
    void absent_cookie_values_expire_the_existing_cookie(String value) {
        rq.setCookie("apiKey",value);
        var cookie=response.getCookie("apiKey");
        assertNotNull(cookie); assertEquals(0,cookie.getMaxAge());
        assertEquals("/",cookie.getPath()); assertTrue(cookie.isHttpOnly());
    }
    @Test void normal_cookie_remains_a_session_cookie() {
        rq.setCookie("apiKey","demo-only");
        var cookie=response.getCookie("apiKey");
        assertNotNull(cookie); assertEquals("demo-only",cookie.getValue());
        assertEquals(-1,cookie.getMaxAge()); assertTrue(cookie.isHttpOnly());
    }
}
