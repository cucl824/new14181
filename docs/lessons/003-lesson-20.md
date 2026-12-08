# 003 · 20강: 로그인 API

## 이전에는

회원가입은 가능했지만 아이디와 비밀번호를 보내 본인인지 확인하고 API Key를 받는 로그인 API가 없었습니다. 글 작성은 API Key가 필요하므로, 가입만으로는 편리하게 글 작성을 실습하기 어려웠습니다.

## 이번에 달라진 점

`POST /api/v1/members/login`과 로그인 요청·응답 record를 추가합니다. username으로 회원을 찾고 저장된 password와 입력 password를 비교합니다.

| 입력/결과 | 응답 |
|---|---|
| 존재하는 회원 + 올바른 비밀번호 | 200 / 200-1, data.item 회원 정보와 data.apiKey |
| 존재하지 않는 아이디 | 401 / 401-1 |
| 비밀번호 불일치 | 401 / 401-2 |
| 빈 값 등 요청 형식 오류 | 400 / 400-1 |

## 요청 흐름

로그인 JSON → `@Valid` 검증 → username으로 DB 조회 → 비밀번호 비교 → 회원 DTO와 기존 API Key 반환

```http
POST /api/v1/members/login
Content-Type: application/json

{"username":"user1","password":"1234"}
```

성공 응답의 중요한 부분은 다음과 같습니다.

```json
{"resultCode":"200-1","data":{"item":{"name":"유저1"},"apiKey":"회원에게-저장되어-있던-UUID"}}
```

이 예시는 응답의 일부만 보여 줍니다. 실제 응답에는 메시지와 회원의 id·생성/수정 일시도 있습니다.

## API Key를 새로 발급하나요?

아닙니다. `Member` 생성자에서 UUID를 만들고 DB에 저장해 둔 값을 로그인 성공 시 돌려줍니다. 따라서 현재 단계에서는 같은 회원이 다시 로그인해도 같은 API Key를 받습니다. 로그인 API가 세션을 만들거나 JWT를 발급하는 구현이 아닙니다.

이 강의 범위에서는 비밀번호를 평문으로 비교합니다. API Key의 만료 시각이나 로그아웃 시 무효화도 구현하지 않습니다.

## 테스트 읽기

원본 통합 테스트의 로그인 성공 응답 검증에 더해, `MemberLoginFailureTest`는 없는 아이디·틀린 비밀번호·빈 요청을 구분해 확인합니다. 글 작성 API의 인증 정보 전달 위치는 아직 URL 쿼리이며 23강에서 바뀝니다.

참고: [원본 020](https://github.com/jhs512/p-14181-2/commit/020), [020-2](https://github.com/jhs512/p-14181-2/commit/020-2).
