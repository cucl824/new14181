# 054 · 71강: 검증된 JWT payload를 Map으로 반환

## 이전 상태 → 이번 변경

isValid는 성공·실패만 알렸습니다. Ut.jwt.payload(secret, jwtStr)를 추가하여 서명·만료를 확인한 뒤 claims Map을 반환하고, 토큰 검증 실패는 null로 돌려줍니다.

## 흐름

검증 키 준비 → parseSignedClaims → 검증된 claims → LinkedHashMap 복사 → 반환.

내용이 필요하면 payload가 이미 검증을 수행하므로 isValid 뒤에 무조건 payload까지 호출해 검증을 두 번 반복할 필요는 없습니다. null인지 확인하지 않고 회원 ID를 꺼내면 안 됩니다.

## 책임 구분

이 유틸리티는 일반 JWT claims를 반환합니다. 회원용 id·username의 존재와 타입 검사는 다음 72강 서비스 계층의 책임입니다. 디코딩만 한 데이터를 반환하는 함수가 아닙니다.

## 확인

정상 토큰의 id·username·iat·exp를 확인하고 만료·다른 키·잘못된 토큰에는 payload가 노출되지 않는지 테스트합니다. 기존 변조 거부와 UTF-8 처리도 유지합니다. 로그인·요청 인증은 아직 연결하지 않았습니다.

출처: [원본 071](https://github.com/jhs512/p-14181-2/tree/071), [JJWT](https://github.com/jwtk/jjwt).
