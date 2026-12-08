# 006 · 23강: Authorization 헤더로 API Key 전달

## 이전에는

글 작성 요청이 `POST /api/v1/posts?apiKey=...` 형태였습니다. 컨트롤러는 쿼리 파라미터 apiKey를 받아 회원을 조회했습니다.

## 이번에 달라진 점

서버의 글 작성 메서드가 `@RequestHeader("Authorization")`으로 헤더를 받습니다. `Bearer ` 문자열을 제거해 API Key를 얻고, 기존과 같이 회원을 조회합니다. 글 작성 테스트와 Postman 요청도 같은 형식으로 바꿉니다.

```http
POST /api/v1/posts
Authorization: Bearer {{apiKey}}
Content-Type: application/json

{"title":"헤더 인증 실습","content":"로그인 후 받은 키로 글을 작성합니다."}
```

실제 전송 전에 Postman이 {{apiKey}}를 저장된 값으로 바꿉니다. 서버가 중괄호 형태의 변수를 해석하는 것은 아닙니다.

## 왜 헤더로 옮기나요?

인증 정보를 URL에 넣으면 URL을 기록하는 로그 등에 남기 쉽습니다. 요청 본문은 글의 제목·내용, Authorization 헤더는 요청자의 인증 정보로 역할을 구분합니다. 헤더로 옮긴 것 자체가 암호화는 아니며, 네트워크 암호화는 HTTPS의 역할입니다.

## 인증 흐름은 그대로입니다

Authorization 헤더 → Bearer 부분 제거 → DB에서 API Key로 회원 조회 → 해당 회원을 글 작성자로 저장

Bearer는 키를 소지한 사람이 그 키로 요청한다는 전달 방식입니다. Bearer라고 해서 JWT여야 하는 것은 아닙니다. 이 단계의 값은 계속 UUID API Key입니다.

## 실패할 때

- 헤더 없이 쿼리 apiKey만 보내면 더 이상 글 작성 인증이 되지 않습니다. 필수 헤더가 없으므로 현재 Spring MVC 설정에서는 400입니다.
- 형식 길이를 만족하더라도 DB에 없는 키이면 401-1입니다.
- 유효한 키이면 201과 작성된 글 정보가 반환됩니다.

이 강의의 파싱은 `authorization.replace("Bearer ", "")`입니다. 접두사를 엄격하게 검사하는 보안 필터를 도입한 단계는 아닙니다. 현재 구현 범위와 완성된 인증 체계를 구분해서 이해합니다.

## 확인

원본 글 작성 테스트를 헤더 방식으로 변경하고, `PostAuthorizationHeaderTest`로 ‘쿼리만으로 우회 불가’와 ‘존재하지 않는 키 차단’을 확인합니다. Postman의 글 작성 요청 URL에서는 apiKey를 빼고, Headers에 Authorization을 추가했습니다.

참고: [원본 023](https://github.com/jhs512/p-14181-2/commit/023).
