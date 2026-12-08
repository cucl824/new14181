# 007 · 24강: Postman Bearer Token 인증 설정

## 이전에는

23강에서는 Postman의 Headers에 `Authorization: Bearer {{apiKey}}`를 직접 입력했습니다. 서버는 그 헤더를 받아 회원을 확인합니다.

## 이번에 달라진 점

서버 코드는 그대로입니다. 글 작성 요청의 직접 입력한 Authorization 헤더를 제거하고, Postman 요청의 인증 설정을 아래처럼 바꿉니다.

1. 글 작성 요청을 선택합니다.
2. Headers에서 직접 추가했던 Authorization 행을 삭제합니다.
3. Authorization 탭의 타입을 Bearer Token으로 선택합니다.
4. Token에는 `{{apiKey}}`만 넣습니다. `Bearer `를 한 번 더 적지 않습니다.

컬렉션 JSON에서는 `request.auth.type`이 bearer이고, bearer.token의 값이 {{apiKey}}입니다. Postman이 실제 요청을 보낼 때 Authorization 헤더를 생성합니다.

## 전송되는 HTTP는 같습니다

```http
Authorization: Bearer 실제_API_Key
```

직접 입력하던 설정을 도구의 인증 기능으로 옮긴 것입니다. JWT로 바뀌거나 서버의 인증 방식이 새로 도입된 것이 아닙니다. Headers의 수동 행을 그대로 두면 중복 헤더가 생길 수 있으므로 제거합니다.

## 21~24강 차이 한 번에 보기

| 강의 | 바뀐 것 | API Key 보관/전달 |
|---|---|---|
| 21강 | 요청에서 같은 값 재사용 | 사람이 컬렉션 변수에 저장 / URL 쿼리 전송 |
| 22강 | 응답 이후 변수 자동 저장 | 로그인 Post-response 스크립트 / URL 쿼리 전송 |
| 23강 | 서버가 읽는 위치 변경 | 변수 자동 저장 / Headers에서 수동 Bearer 헤더 |
| 24강 | Postman의 헤더 생성 방법 변경 | 변수 자동 저장 / Authorization의 Bearer Token 설정 |

22강은 **저장 자동화**, 24강은 **전송 설정**입니다. 서로 다른 일을 합니다.

## 처음부터 확인

서버를 실행하고 최신 컬렉션을 Import합니다. apiKey가 빈 상태에서 로그인 요청을 보내면 자동 저장됩니다. 이어서 글 작성이 201인지 확인합니다. username을 user2로 바꾸고 다시 로그인한 뒤 작성하면 user2가 작성자가 됩니다.

과거 21~23강 설정을 그대로 실습하려면 해당 학습 커밋의 컬렉션 파일을 사용합니다. 최신 파일은 24강까지 반영된 완성본입니다.

## 검증

Newman으로 컬렉션을 실행해 로그인부터 글 작성까지 확인했습니다. 글 작성 실제 요청에 Authorization 헤더가 정확히 하나 생성되고, URL 쿼리에 API Key가 없는지도 검사합니다. 이어 다른 회원으로 로그인했을 때 응답의 작성자가 바뀌는지 확인합니다.

참고: [24강](https://www.slog.gg/p/14181#24강). 이 강의 역시 별도의 서버 코드 커밋이 없는 Postman 설정 단계입니다.
