# 080 · 97강: 기존 API로 연결하는 학습용 Security 설정

## 이전 상태 → 이번 변경

기본 Security가 기존 API를 먼저 차단했습니다. SecurityFilterChain을 정의해 요청을 permitAll로 라우팅하고 CSRF를 해제하며 H2 콘솔 경로·동일 출처 iframe 정책을 설정합니다.

## 범위와 실제 보호

permitAll은 이 단계에서 Security의 경로 접근 제한을 열어 기존 컨트롤러 검사를 계속 사용한다는 뜻입니다. 관리자·작성자 검사가 사라지는 것은 아닙니다. 내장 H2 콘솔 자체의 활성화와 접근 정책 설정도 별개입니다.

CSRF 해제는 강의의 중간 설정입니다. 인증 쿠키를 사용하는 서비스에 REST라는 이유만으로 안전하다고 적용할 수는 없습니다. 관련 조건은 98강에서 구분합니다.

## 확인

공개 조회·로그인 요청은 다시 처리되고 인증 없는 글 작성은 기존 Rq에서 401이 되는지 검증합니다. 96강의 차단 관찰 테스트 기대값을 현재 설정에 맞춰 바꾸고 전체 업무 검증을 다시 실행합니다.

출처: [원본 097](https://github.com/jhs512/p-14181-2/tree/097), [Spring CSRF 설명](https://docs.spring.io/spring-security/reference/servlet/exploits/csrf.html).
