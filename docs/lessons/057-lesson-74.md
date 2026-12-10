# 057 · 74강: 로그인 성공 시 Access Token도 발급

## 이전 상태 → 이번 변경

JWT 함수는 준비됐지만 로그인은 API Key만 반환했습니다. 이제 비밀번호 확인 후 MemberService.genAccessToken을 호출하고 JSON의 data.accessToken 및 HttpOnly accessToken 쿠키를 추가합니다. 기존 API Key도 계속 반환합니다.

## 로그인·로그아웃 흐름

아이디 조회 → 비밀번호 확인 → 회원 JWT 생성 → apiKey·accessToken 쿠키 설정 → 회원 DTO와 두 인증 값 반환.

로그아웃은 두 쿠키를 모두 삭제합니다. DB 키 교체나 발급된 JWT의 즉시 무효화는 아닙니다. 쿠키는 세션 수명이고 JWT 내부 exp는 설정한 20분 수명이므로 구분합니다.

## 설계와 기존 코드 연결

외부 호출자는 MemberService만 사용하고 AuthTokenService의 메서드는 같은 패키지로 범위를 줄입니다. 기존 MemberService 직접 생성 단위 테스트도 새 의존성을 mock으로 공급하도록 맞췄습니다. 이전 중복 가입 검증은 유지합니다.

Postman 로그인 스크립트는 두 값이 모두 정상 문자열일 때 함께 갱신하고 실패·누락 응답에는 기존 값을 보존합니다. 성공한 로그아웃에서 두 변수 모두 비웁니다. 토큰 출력문과 로그인 MockMvc 전체 출력도 제외했습니다.

## 확인과 다음 단계

로그인 JSON·두 쿠키의 값, 기존 인가와 claims 검증을 전체 Java 테스트로 확인합니다. Postman 스크립트는 성공·실패·누락·잘못된 형식을 테스트합니다. **현재 Rq는 아직 API Key 인증만 사용합니다.** JWT를 우선 사용하는 변경은 75강입니다.

출처: [원본 074~074-2](https://github.com/jhs512/p-14181-2/tree/074-2). claims 방어·환경변수 분리·기존 테스트·Postman 흐름을 함께 유지했습니다.
