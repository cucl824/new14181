# 047 · 64강: JJWT와 AuthTokenService 뼈대

## 이전 상태 → 이번 변경

서명 원리를 별도 가상 예제로 확인했습니다. 이제 Gradle에 jjwt-api·jjwt-impl·jjwt-jackson 0.13.0을 추가하고 Spring 서비스 AuthTokenService와 테스트 클래스를 준비합니다.

| 의존성 | 역할 |
|---|---|
| jjwt-api | 컴파일할 때 사용할 공개 API |
| jjwt-impl | 실행 시 실제 구현 |
| jjwt-jackson | 실행 시 JSON 직렬화·역직렬화 연결 |

## 왜 분리하나 / 흐름

회원 관련 토큰 정책은 AuthTokenService, JWT 라이브러리 호출은 이후 Ut.jwt가 담당할 예정입니다. 컨트롤러 곳곳에서 직접 JJWT를 호출하는 중복을 줄이려는 설계입니다. 이 강의에서는 서비스를 Spring 빈으로 등록하는 데까지만 진행합니다.

## 확인

Gradle 의존성 해석과 컴파일을 수행하고, AuthTokenService가 주입되는 원본 테스트 및 기존 전체 테스트를 실행합니다. 로그인 응답이나 Rq 인증은 아직 변경하지 않았습니다. 다음 65강에서 실제 JWT 생성 테스트를 추가합니다.

출처: [원본 064](https://github.com/jhs512/p-14181-2/tree/064), [JJWT 공식 설명](https://github.com/jwtk/jjwt).
