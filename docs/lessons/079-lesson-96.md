# 079 · 96강: Security 기본 동작 관찰

## 이전 상태 → 이번 변경

기존 Rq 인증을 유지한 채 Spring Security와 테스트 의존성을 추가합니다. 아직 커스텀 SecurityFilterChain이 없어 기본 보안이 먼저 작동합니다.

## 왜 기존 로그인만으로 안 되나

Security는 Rq가 확인한 Member를 자동으로 알지 못합니다. 컨트롤러 전에 기본 필터가 요청을 차단하므로 기존 API 로그인·Bearer 요청이 그대로 동작한다고 가정할 수 없습니다.

## 확인과 중간 상태

별도 관찰 테스트에서 JSON API 조회의 401과 CSRF 없는 로그인 POST의 403을 확인합니다. 이 커밋은 강의 의도대로 기본 보안의 차단을 관찰하는 중간 상태이며 기존 업무 테스트 전체가 통과하는 설정은 아닙니다. 97강에서 기존 컨트롤러 흐름으로 라우팅할 학습용 체인을 명시합니다.

기본 Security의 사용자와 기존 DB 회원은 다릅니다. 로그에 생성된 기본 개발 비밀번호를 기존 서비스 비밀번호로 취급하지 않습니다.

출처: [원본 096](https://github.com/jhs512/p-14181-2/tree/096), [Spring Security 구조](https://docs.spring.io/spring-security/reference/servlet/architecture.html).
