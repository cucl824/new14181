# 039 · 56강: Swagger에서 쿠키 로그인·로그아웃 실습

## 이전 상태 → 이번 변경

서버에 로그인·로그아웃 API가 준비되었습니다. 이 강의는 새 서버 구현 대신 Swagger와 HTTP 클라이언트에서 쿠키 흐름을 관찰하는 단계입니다. [동일 흐름의 HTTP 예제](../../examples/http/swagger-cookie-flow.http)를 추가했습니다.

## 직접 해볼 순서

1. 서버 실행 후 http://localhost:8080/swagger-ui/index.html 에 접속합니다.
2. API 그룹을 apiV1으로 선택하고 POST /api/v1/members/login의 Try it out에서 로컬 샘플 user1 / 1234로 요청합니다.
3. GET /api/v1/members/me를 실행합니다. 브라우저가 같은 호스트의 apiKey 쿠키를 전송하면 200입니다.
4. DELETE /api/v1/members/logout을 실행한 다음 내 정보를 다시 호출하면 401입니다.

아직 Authorize 버튼의 Bearer 설정은 추가하지 않았습니다. 그 설정은 57강입니다. 이 단계는 브라우저의 쿠키 저장·전송 기능을 이용합니다. 실제 키를 화면 캡처나 공유 문서에 복사하지 않습니다.

## 왜 별도 로그인 화면 없이 가능한가

Swagger UI도 브라우저에서 API를 호출하는 클라이언트입니다. 로그인 응답의 Set-Cookie를 브라우저가 처리하며, HttpOnly여도 다음 요청에는 쿠키를 보낼 수 있습니다. OpenAPI가 자체적으로 회원 인증을 해주는 것은 아닙니다.

## 검증한 범위

실행 중인 로컬 서버에서 Swagger HTML 200과 apiV1 명세의 login/logout/me 경로를 확인했습니다. 같은 서버의 실제 쿠키 저장소 흐름은 Postman 14요청·15검증으로 확인했습니다. 위 UI 클릭 순서는 사용자가 따라할 안내이며 UI 자동 조작 결과로 기록한 것은 아닙니다.

출처: [강의 56강](https://www.slog.gg/p/14181). 별도 원본 서버 변경이 없는 실습 강의입니다.
