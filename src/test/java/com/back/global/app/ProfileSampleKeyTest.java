package com.back.global.app;

import com.back.domain.member.member.entity.Member;
import com.back.domain.member.member.service.MemberService;
import com.back.domain.post.post.service.PostService;
import com.back.global.initData.BaseInitData;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.core.env.Environment;
import org.springframework.mock.env.MockEnvironment;
import org.springframework.test.util.ReflectionTestUtils;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProfileSampleKeyTest {
    @Test void test_profile_is_recognized_without_inverting_the_condition() {
        Environment previous=(Environment)ReflectionTestUtils.getField(AppConfig.class,"environment");
        try {
            var environment=new MockEnvironment(); environment.setActiveProfiles("test");
            new AppConfig().setEnvironment(environment);
            assertTrue(AppConfig.isTest()); assertTrue(AppConfig.isNotProd()); assertFalse(AppConfig.isProd());
            environment.setActiveProfiles("prod");
            assertFalse(AppConfig.isTest()); assertTrue(AppConfig.isProd()); assertFalse(AppConfig.isNotProd());
        } finally { new AppConfig().setEnvironment(previous); }
    }
    @ParameterizedTest @ValueSource(booleans={true,false})
    void predictable_keys_are_only_used_outside_prod(boolean notProd) {
        var members=mock(MemberService.class); var posts=mock(PostService.class);
        var created=new ArrayList<Member>();
        when(members.join(anyString(),anyString(),anyString())).thenAnswer(call->{
            var member=new Member(call.getArgument(0),call.getArgument(1),call.getArgument(2));
            created.add(member); return member;
        });
        try(var settings=mockStatic(AppConfig.class)) {
            settings.when(AppConfig::isNotProd).thenReturn(notProd);
            new BaseInitData(posts,members).work1();
        }
        assertEquals(5,created.size());
        for(var member:created) {
            if(notProd) assertEquals(member.getUsername(),member.getApiKey());
            else assertNotEquals(member.getUsername(),member.getApiKey());
        }
    }
}
