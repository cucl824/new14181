# 052 · 69강: JWT를 검증한 뒤 payload 추출

## 이전 상태 → 이번 변경

JWT 생성 여부만 보던 원본 테스트에 JJWT parser 검증과 claims 비교를 추가합니다. 새 서비스 기능 대신 라이브러리의 읽기·검증 API를 테스트에서 먼저 익히는 단계입니다.

## 읽는 순서

`Jwts.parser → verifyWith(검증 키) → build → parseSignedClaims(토큰) → getPayload`

단순 Base64url 디코딩과 다르게 서명과 만료를 확인하는 parser를 사용합니다. 검증이 성공한 결과를 Map으로 옮겨 원래 넣은 name·age가 보존됐는지 비교합니다.

## 왜 이 순서인가

클라이언트가 보낸 payload를 먼저 신뢰하면 id나 권한을 바꾼 데이터를 사용할 수 있습니다. 검증된 claims만 애플리케이션 판단에 사용해야 합니다. 검증 실패 경계는 다음 70강의 공통 검증 함수와 함께 테스트합니다.

## 확인

원본 테스트의 생성→검증→payload 비교와 기존 전체 테스트를 실행합니다. 검증 키는 로컬 학습 값이며 토큰 원문을 출력하지 않습니다. Rq는 아직 JWT를 사용하지 않습니다.

출처: [원본 069](https://github.com/jhs512/p-14181-2/tree/069), [JJWT 서명 검증](https://github.com/jwtk/jjwt).
