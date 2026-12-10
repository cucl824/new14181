# 058 · 75강: Access Token 우선 인증과 API Key fallback

## 이전 상태 → 이번 변경

로그인은 두 값을 발급하지만 Rq는 API Key만 읽었습니다. 이제 헤더나 쿠키에서 두 값을 받고 accessToken을 먼저 검증합니다. MemberService에 payload·findById 위임 함수를 추가해 외부가 AuthTokenService를 직접 알 필요를 줄입니다.

## 전달 형식

- 헤더: `Authorization: Bearer apiKey accessToken` (JWT 생략 가능)
- 쿠키: apiKey와 선택적인 accessToken

강의용 복합 헤더 형식이며 일반적인 JWT 단독 Bearer 형식과 다릅니다. 비어 있지 않은 Authorization이 있으면 쿠키보다 우선합니다.

## 인증 순서

1. 선택한 헤더 또는 쿠키에서 API Key와 JWT를 읽습니다.
2. API Key 값이 비었으면 401-1입니다. JWT만 보내는 것은 지원하지 않습니다.
3. JWT가 유효한 회원 payload라면 id로 회원을 조회합니다.
4. JWT가 없거나 무효·만료·회원 없음이면 선택한 API Key로 조회합니다.
5. 그래도 회원이 없으면 401-3입니다. 인증 이후 작성자 인가는 그대로 수행합니다.

유효한 JWT가 있으면 API Key는 존재만 확인하고 그 키의 DB 검증은 하지 않습니다. 서로 다른 회원의 키와 JWT가 오면 JWT 회원이 선택됩니다. 이를 두 인증 값의 결합 검증이라고 설명하면 안 됩니다. JWT 실패 후 쿠키의 다른 API Key로 우회하는 것도 아닙니다.

## 이 단계의 한계와 원본 대비 보완

원본처럼 유효 JWT에도 임시 findById 조회가 남습니다. DB 조회 없는 인증·자동 JWT 재발급은 75강 범위에 없습니다. JWT가 만료돼도 API Key가 유효하면 인증되지만 토큰을 새로 주지는 않습니다.

원본의 공백 split은 빈 Bearer에서 배열 접근 오류가 나고 기존 공백 허용 계약도 바뀔 수 있어, 자격 문자열을 trim하고 안전하게 나누도록 보완했습니다. 72강 claims 타입 검사, 73강 환경변수 키 분리, 기존 BaseEntity 비교·인가 테스트도 유지합니다.

## 검증

기존 헤더·쿠키·인가 테스트에 JWT 우선순위, 무효/만료 fallback, JWT 회원 없음, API Key 누락, 빈 Bearer, 잘못된 signed claims, 타인 글 수정 거부를 추가합니다. 실제 로그인 쿠키 두 개와 두 회원의 전체 HTTP 흐름도 확인합니다.

Postman은 두 변수를 헤더로 전달하고 공유 초기값은 비워 둡니다. README를 18~75강·001~058 커밋 기준으로 정리했습니다. 76강 이후 코드는 적용하지 않았습니다.

출처: [원본 075](https://github.com/jhs512/p-14181-2/tree/075), [강의 목차](https://www.slog.gg/p/14181).
