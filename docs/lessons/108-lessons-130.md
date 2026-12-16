# 108 · 130강: WithUserDetails로 업무 테스트 인증 준비

## 이전 → 변경

여러 업무 테스트가 회원 조회 → API Key 추출 → Authorization 헤더 추가를 반복했습니다. @WithUserDetails("user1"/"admin" 등)로 인증 상태를 준비하도록 정리합니다. CustomUserDetailsService가 회원을 찾아 SecurityUser를 반환하고, Member.getAuthorities()를 필터와 로더가 함께 사용합니다.

## 흐름과 역할

테스트 실행 전 → UserDetailsService.loadUserByUsername → 회원 조회·역할 구성 → SecurityContext 준비 → MockMvc 업무 요청. 실제 로그인 API를 호출하거나 JWT를 발급하는 과정은 아닙니다. 테스트의 목적이 글 작성·수정·관리자 권한이라면 반복 인증 준비를 줄일 수 있습니다.

원본 130의 로더 부재 실패 단계와 130-2·130-3의 해결을 한 강의로 기록합니다. 운영 API는 계속 커스텀 키/JWT 필터로 인증하며 폼 로그인을 활성화한 것은 아닙니다.

## 유지한 실제 인증 검증

토큰 변조·만료·재발급·헤더/쿠키 우선순위·로그인 쿠키·실제 HTTP 테스트는 헤더·쿠키를 직접 전달합니다. @WithUserDetails만 통과했다고 실제 토큰 인증까지 검증했다고 보지 않습니다. 이전의 마지막 재발급 쿠키 검증도 유지했습니다.

## 확인

일반 회원의 id·이름·빈 비밀번호·관리자 역할 부재, 관리자 역할, 존재하지 않는 회원의 UsernameNotFoundException을 별도로 확인합니다. 역할을 Member에 모아 실제 필터와 테스트 인증의 정책 차이를 줄입니다. 모든 업무·인증 회귀 테스트를 함께 실행합니다.

출처: [130강](https://www.slog.gg/p/14181), [원본 130-3](https://github.com/jhs512/p-14181-2/tree/130-3), [Spring Security 테스트 인증](https://docs.spring.io/spring-security/reference/servlet/test/method.html).