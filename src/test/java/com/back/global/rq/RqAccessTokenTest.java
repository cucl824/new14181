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
    @Test void valid_access_token_uses_member_id_before_api_key_lookup() {
        request.addHeader("Authorization","Bearer long-key signed-token");
        when(members.payload("signed-token")).thenReturn(Map.of("id",3,"username","sample"));
        when(members.findById(3)).thenReturn(Optional.of(actor));
        assertSame(actor,rq.getActor()); verify(members).findById(3); verify(members,never()).findByApiKey(anyString());
    }
    @Test void broken_access_token_falls_back_to_api_key() {
        request.addHeader("Authorization","Bearer long-key broken-token");
        when(members.payload("broken-token")).thenReturn(null);
        when(members.findByApiKey("long-key")).thenReturn(Optional.of(actor));
        assertSame(actor,rq.getActor()); verify(members).findByApiKey("long-key");
    }
    @Test void missing_member_in_jwt_falls_back_to_api_key() {
        request.addHeader("Authorization","Bearer long-key signed-token");
        when(members.payload("signed-token")).thenReturn(Map.of("id",99,"username","removed"));
        when(members.findById(99)).thenReturn(Optional.empty());
        when(members.findByApiKey("long-key")).thenReturn(Optional.of(actor));
        assertSame(actor,rq.getActor());
    }
    @Test void access_cookie_without_api_key_is_rejected_before_validation() {
        request.setCookies(new Cookie("accessToken","signed-token"));
        var error=assertThrows(ServiceException.class,rq::getActor);
        assertEquals("401-1",error.getRsData().resultCode()); verifyNoInteractions(members);
    }
    @Test void header_tokens_take_precedence_over_cookie_tokens() {
        request.addHeader("Authorization","Bearer header-key header-token");
        request.setCookies(new Cookie("apiKey","cookie-key"),new Cookie("accessToken","cookie-token"));
        when(members.payload("header-token")).thenReturn(Map.of("id",3,"username","sample"));
        when(members.findById(3)).thenReturn(Optional.of(actor));
        assertSame(actor,rq.getActor()); verify(members,never()).payload("cookie-token");
    }
}
