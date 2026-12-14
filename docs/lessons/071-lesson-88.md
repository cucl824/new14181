# 071 · 88강: 무효 Access Token을 API Key로 재발급

## 이전 상태 → 이번 변경

JWT가 무효하면 API Key로 인증만 하던 흐름에 새 JWT 응답을 추가합니다. 무효 JWT가 실제로 전달됐고 API Key 조회가 성공한 경우 accessToken 쿠키와 Authorization 응답 헤더에 새 값을 보냅니다.

## 동작 과정

JWT 검증 실패 → API Key DB 조회 → 회원 JWT 생성 → HttpOnly 쿠키·응답 헤더 → 클라이언트가 다음 요청에 새 JWT 사용.

응답 Authorization에는 Bearer 접두사 없이 JWT 원문을 넣는 강의 계약입니다. Postman의 컬렉션 응답 스크립트가 그 값을 저장하며 토큰은 출력하지 않습니다. 유효 JWT는 유지하고, JWT가 아예 없는 API Key 전용 요청은 이 재발급 분기에 들어가지 않습니다.

## 확인

깨진 JWT의 재발급, 유효 JWT·API Key 전용 요청의 미재발급, 새 토큰의 회원 정보·쿠키 속성을 검증합니다. Postman은 헤더 없음·공백일 때 이전 값을 유지합니다. API Key 자체의 회전·재사용 탐지는 구현하지 않았습니다.

출처: [원본 088~088-2](https://github.com/jhs512/p-14181-2/tree/088-2). 결정적 재발급 검증과 클라이언트 응답 갱신을 보완했습니다.
