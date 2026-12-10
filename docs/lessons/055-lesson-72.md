# 055 · 72강: JWT를 회원 payload로 해석하는 서비스

## 이전 상태 → 이번 변경

Ut.jwt.payload는 검증된 일반 claims를 돌려줍니다. AuthTokenService.payload(accessToken)가 이를 호출하고 회원 id·username만 반환하도록 연결합니다. 키와 유효 기간은 이 단계에서 서비스 필드로 모읍니다.

## 흐름

토큰 → Ut.jwt 검증·추출 → null 확인 → 회원 claims 형태 확인 → id·username Map 반환.

서명이 맞아도 다른 용도의 토큰이거나 필드가 없을 수 있습니다. 원본의 직접 캐스팅 대신 숫자 회원 ID의 정수·양수·int 범위, 문자열 username의 존재·공백 여부를 확인하도록 보완했습니다. 맞지 않으면 null이며 ClassCastException·NullPointerException으로 500을 내지 않습니다.

## 책임 구분

Ut는 JWT 기술, AuthTokenService는 회원 토큰 정책을 담당합니다. 일반 claims에는 iat·exp 등이 있지만 서비스 반환값은 필요한 회원 정보만 선택합니다. 기존 API Key 인증은 아직 그대로입니다.

## 확인

회원 생성 토큰 해석, 민감 값 제외, 필수 claims 누락, 잘못된 타입·ID 범위·공백 이름, 만료·깨진 토큰을 검증합니다. 테스트는 같은 패키지에서 서비스를 호출하므로 다음 단계의 외부 공개 범위 축소에도 유지할 수 있습니다.

출처: [원본 072](https://github.com/jhs512/p-14181-2/tree/072). 원본 대비 claims 타입·범위 방어와 경계 테스트를 추가했습니다.
