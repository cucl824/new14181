# 059 · 76강: 75강까지의 JWT 인증 구조 정리

## 이전 상태 → 이번 정리

로그인·토큰 생성·검증·요청 인증을 각각 구현했습니다. 이번 강의는 서버 코드를 바꾸지 않고 현재 흐름을 연결합니다.

로그인 비밀번호 확인 → API Key·accessToken 발급 → 헤더 또는 쿠키 전달 → Rq의 JWT 우선 검증 → 회원 id 조회 → 실패하면 API Key 조회 → 작성자 인가 순서입니다.

| 구분 | 현재 구현 |
|---|---|
| API Key | DB 회원의 UUID, 비운영 샘플만 이름과 같음 |
| JWT | id·username·iat·exp를 서명, 기본 20분 |
| 헤더 | Bearer apiKey accessToken, JWT는 생략 가능 |
| 쿠키 | 두 인증 값을 HttpOnly·Path=/로 전달 |
| API Key | Rq에서는 값의 존재가 필수, JWT가 유효하면 키 조회 생략 |
| JWT 회원 | 아직 findById로 DB 조회 |
| 무효 JWT | API Key fallback, 아직 토큰 재발급 없음 |

## 왜 정리하나

서명 검증, DB 회원 조회, 데이터 변경 권한은 서로 다른 단계입니다. JWT가 유효하다고 타인 글을 수정할 수 없고, HttpOnly가 토큰 내용의 암호화를 뜻하지도 않습니다. 로그인 쿠키 삭제는 DB 키·JWT의 서버 무효화와 다릅니다.

## 직접 확인

[Rq](../../src/main/java/com/back/global/rq/Rq.java), MemberService, AuthTokenService, Ut.jwt 순으로 읽고 같은 로그인·쿠키·인가 테스트를 연결합니다. 76강에는 원본 코드 커밋이 없으므로 현재 구현을 설명하는 문서로 기록합니다. 이후 재발급·무조회 인증을 완성했다고 앞당겨 설명하지 않습니다.

출처: [강의 76강](https://www.slog.gg/p/14181), [이전 원본 075](https://github.com/jhs512/p-14181-2/tree/075).
