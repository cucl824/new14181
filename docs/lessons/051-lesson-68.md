# 051 · 68강: 회원 정보로 Access Token 생성

## 이전 상태 → 이번 변경

Ut.jwt가 임의 Map을 받던 단계에서 AuthTokenService.genAccessToken(member)를 구현합니다. 회원의 id·username만 선택해 유틸리티에 전달합니다.

## 책임과 흐름

`Member → AuthTokenService: 회원 claims·키·유효 기간 결정 → Ut.jwt: JJWT 생성 → JWT 문자열`

컨트롤러가 회원 엔티티 전체를 직렬화하지 않게 정책을 서비스에 모읍니다. password·apiKey는 claims에 포함하지 않습니다. 서버가 토큰 문자열을 DB에 저장하는 변경은 없습니다.

## 이 단계의 설정

원본은 공개된 학습용 키와 1년 유효 기간을 함수 안에 사용합니다. 로컬 강의의 중간 단계이며 운영용 키가 아닙니다. 73강에서 설정·환경변수와 20분 기본값으로 이동합니다. 로그인 응답에 토큰을 추가하는 것은 74강입니다.

## 확인

원본 생성 테스트와 별도 계약 테스트로 서명 검증 후 회원 id·username, 민감 값 제외, 발급·만료 시각 차이를 확인합니다. 생성 토큰은 콘솔에 출력하지 않습니다.

출처: [원본 068](https://github.com/jhs512/p-14181-2/tree/068), [강의 목차](https://www.slog.gg/p/14181).
