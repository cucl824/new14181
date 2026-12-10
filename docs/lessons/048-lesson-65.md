# 048 · 65강: JJWT로 서명 JWT 생성

## 이전 상태 → 이번 변경

서비스 뼈대만 있던 상태에서 JJWT builder로 JWT를 만드는 테스트를 추가합니다. 테스트 데이터는 name=Paul, age=23이며 실제 회원 인증과 연결하지 않습니다.

## 생성 흐름

비밀 키 문자열 → UTF-8 바이트 → Keys.hmacShaKeyFor → claims → issuedAt(iat) → expiration(exp) → signWith → compact.

이 단계의 테스트는 학습용 긴 유효 기간을 사용합니다. 실제 회원 토큰의 설정 관리는 73강에서 도입합니다. 생성한 JWT나 키를 콘솔에 출력하지 않도록 원본의 출력문을 제외했습니다.

## 읽을 수 있는 내용과 믿을 수 있는 내용

서명 JWT는 보통 header.payload.signature 세 부분입니다. payload를 Base64url 디코딩하는 데는 비밀 키가 필요하지 않습니다. 별도 테스트로 Paul·23이 읽히는 것을 확인합니다. 읽을 수 있다는 사실은 서명 검증 성공과 다릅니다. 비밀번호나 기존 API Key를 payload에 넣으면 안 됩니다.

## 확인

원본의 JWT 생성 테스트와 payload 가시성 테스트를 포함해 전체 테스트를 실행합니다. 검증·추출 함수는 이후 강의에서 도입하며, 지금 로그인 응답과 Rq 인증은 그대로입니다. 실제 자격 증명을 온라인 디코더에 보내는 실습은 하지 않습니다.

출처: [원본 065](https://github.com/jhs512/p-14181-2/tree/065), [JJWT 생성 API](https://github.com/jwtk/jjwt).
