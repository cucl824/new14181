package com.back.global.rq;

import com.back.domain.member.member.entity.Member;
import com.back.domain.member.member.service.MemberService;
import com.back.global.exception.ServiceException;
import jakarta.servlet.http.Cookie;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import java.util.Map;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class RqAccessTokenTest {
    private final MemberService members=mock(MemberService.class);
    private final MockHttpServletRequest request=new MockHttpServletRequest();
    private final Rq rq=new Rq(members,request,new MockHttpServletResponse());
    private final Member actor=new Member("sample","1234","회원");
    @Test void valid_access_token_creates_snapshot_without_member_query() {
        request.addHeader("Authorization","Bearer long-key signed-token");
        when(members.payload("signed-token")).thenReturn(Map.of("id",3,"username","sample","name","회원"));
        var snapshot=rq.getActor(); assertEquals(3,snapshot.getId()); assertEquals("sample",snapshot.getUsername()); assertNull(snapshot.getApiKey()); verify(members,never()).findById(anyInt()); verify(members,never()).findByApiKey(anyString());
    }
    @Test void broken_access_token_falls_back_to_api_key() {
        request.addHeader("Authorization","Bearer long-key broken-token");
        when(members.payload("broken-token")).thenReturn(null);
        when(members.findByApiKey("long-key")).thenReturn(Optional.of(actor));
        assertSame(actor,rq.getActor()); verify(members).findByApiKey("long-key");
    }
    @Test void valid_jwt_snapshot_does_not_check_current_database_membership() {
        request.addHeader("Authorization","Bearer long-key signed-token");
        when(members.payload("signed-token")).thenReturn(Map.of("id",99,"username","removed","name","제거된 회원"));
        assertEquals(99,rq.getActor().getId()); verify(members,never()).findById(anyInt()); verify(members,never()).findByApiKey(anyString());
    }
    @Test void access_cookie_without_api_key_is_rejected_before_validation() {
        request.setCookies(new Cookie("accessToken","signed-token"));
        var error=assertThrows(ServiceException.class,rq::getActor);
        assertEquals("401-1",error.getRsData().resultCode()); verifyNoInteractions(members);
    }
    @Test void header_tokens_take_precedence_over_cookie_tokens() {
        request.addHeader("Authorization","Bearer header-key header-token");
        request.setCookies(new Cookie("apiKey","cookie-key"),new Cookie("accessToken","cookie-token"));
        when(members.payload("header-token")).thenReturn(Map.of("id",3,"username","sample","name","회원"));
        assertEquals(3,rq.getActor().getId()); verify(members,never()).payload("cookie-token");
    }
}
