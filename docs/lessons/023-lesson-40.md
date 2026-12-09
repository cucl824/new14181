# 023 · 40강: 인증한 내 정보 조회 API

## 이전 → 이번 변경

로그인 응답으로 회원 정보를 받았지만 현재 인증 키가 누구의 것인지 조회하는 API는 없었습니다. GET /api/v1/members/me를 추가하고 Rq.getActor로 확인한 회원을 MemberDto에 담아 반환합니다.

```http
GET /api/v1/members/me
Authorization: Bearer 회원_API_Key
```

## 누구의 정보를 조회하나요?

URL의 임의 회원 ID가 아니라 인증 키의 주인입니다. 다른 id 쿼리를 붙여도 그 사람의 정보로 바뀌지 않습니다. 별도의 ‘모든 회원 정보 조회’ 기능을 추가한 것이 아닙니다.

응답은 data에 회원 ID·이름·생성/수정 일시를 담으며 비밀번호와 API Key는 포함하지 않습니다. 로그인 응답과 달리 data.item이 아니라 data 자체가 회원 DTO입니다.

## 확인

원본 정상 조회 테스트에 더해 user2 키와 다른 id 쿼리로 요청해도 user2 정보인지, 인증 정보 필드가 없는지 확인합니다. 쿼리에 API Key만 넣어 인증을 우회하는 요청도 401로 차단합니다.

Postman은 로그인 직후 내 정보를 조회합니다. 아직 서버는 Authorization 인증만 읽으며 쿠키 인증 지원은 뒤의 51강입니다.

참고: [원본 040](https://github.com/jhs512/p-14181-2/commit/040), [040-2](https://github.com/jhs512/p-14181-2/commit/040-2).
