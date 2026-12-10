# 049 · 66강: JWT 생성 중복을 Ut.jwt.toString으로 추출

## 이전 상태 → 이번 변경

테스트가 JJWT builder를 직접 조립했습니다. 표준 유틸리티 Ut.jwt.toString(secret, expireSeconds, body)로 claims·발급 시각·만료·서명을 만드는 코드를 옮깁니다.

## 왜 추출하나 / 흐름

호출자는 키·수명·데이터를 넘기고, 유틸리티는 JJWT 호출을 담당합니다. 이후 AuthTokenService가 회원 claims와 토큰 정책을 정하면 생성 방법을 다시 작성하지 않아도 됩니다.

`Map → Claims → 현재 시각 → 현재 시각 + 1000L × 유효 초 → 서명 키 → compact`

1000L을 사용해 밀리초 계산을 long으로 수행합니다. 문자열을 키 바이트로 바꾸는 문자셋은 원본의 기본 문자셋 대신 UTF-8로 고정했습니다. 생성한 토큰은 로그에 출력하지 않습니다.

## 확인

원본의 유틸리티 생성 테스트와 기존 JJWT 직접 생성 테스트를 함께 실행합니다. 로그인·요청 인증은 아직 API Key만 사용합니다. JWT 검증 및 payload 추출 함수는 70~71강에서 추가합니다.

출처: [원본 066](https://github.com/jhs512/p-14181-2/tree/066), [JJWT](https://github.com/jwtk/jjwt).
