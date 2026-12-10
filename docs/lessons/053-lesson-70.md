# 053 · 70강: JWT 검증을 Ut.jwt.isValid로 공통화

## 이전 상태 → 이번 변경

테스트가 JJWT parser를 직접 사용했습니다. 이제 Ut.jwt.isValid(secret, jwtStr)가 서명·만료 검증 결과를 boolean으로 반환합니다. 토큰 해석 중 검증 실패는 false로 처리합니다.

## 흐름과 반환값

키 바이트 준비 → parser에 검증 키 지정 → parseSignedClaims → 성공 true / 검증 예외 false.

true는 이 키로 서명됐고 parser가 만료 등 기본 검증을 통과했다는 뜻입니다. 회원 존재·작성자 권한·애플리케이션별 claims 형태까지 보장하는 함수는 아닙니다. 잘못된 서버 키 설정 자체는 토큰 오류와 구분해야 합니다.

## 확인

정상 토큰 외에 payload 변조, 다른 검증 키, 이미 만료된 토큰, 잘못된 형식·서명 없는 토큰을 검증합니다. 만료 테스트는 과거 만료 시각으로 만들어 기다리지 않고 실행합니다. 키 바이트의 UTF-8 처리와 토큰 미출력도 유지합니다.

출처: [원본 070](https://github.com/jhs512/p-14181-2/tree/070), [JJWT 검증](https://github.com/jwtk/jjwt).
