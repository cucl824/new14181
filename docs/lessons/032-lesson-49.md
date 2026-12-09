# 032 · 49강: apiKey 쿠키에 Path와 HttpOnly 설정

## 이전 상태 → 이번 변경

48강은 쿠키 이름과 값만 설정했습니다. Rq.setCookie에서 쿠키 객체를 만든 뒤 `setPath("/")`, `setHttpOnly(true)`를 적용합니다.

| 설정 | 의미 |
|---|---|
| Path=/ | 이 호스트의 `/api/v1/members`뿐 아니라 다른 경로에도 전송할 수 있음 |
| HttpOnly | document.cookie 같은 JavaScript API에서 이 쿠키를 읽을 수 없음 |
| Max-Age/Expires 미지정 | 브라우저 세션 쿠키. 서버 키 자체의 만료 시간을 정한 것은 아님 |

Path는 인증·인가 장치가 아닙니다. 경로에 맞아 쿠키가 전달되더라도 서버가 키와 작성자 권한을 검사해야 합니다. HttpOnly와 HTTPS 전송 제한인 Secure도 서로 다른 속성입니다.

## 요청 흐름

로그인 성공 → Set-Cookie: apiKey=...; Path=/; HttpOnly → 클라이언트 저장 → 조건에 맞는 다음 요청의 Cookie 헤더에 자동 포함.

HttpOnly가 있어도 fetch 등의 HTTP 요청에는 쿠키가 전달될 수 있습니다. 브라우저는 쿠키를 저장·전송하지만 JS는 해당 쿠키 값을 읽지 못합니다. 자세한 조건은 [MDN Set-Cookie](https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Headers/Set-Cookie)를 참고합니다.

## 직접 확인

원본 로그인 테스트에 쿠키의 Path와 HttpOnly 단언을 추가했습니다. 전체 테스트와 bootJar를 실행하고, 로컬 실제 HTTP 로그인 응답의 쿠키 속성도 확인합니다. 키 원문은 문서나 콘솔에 출력하지 않습니다.

## 이 단계의 범위

- JSON의 data.apiKey 반환은 유지되어 응답 본문에서는 키를 읽을 수 있습니다. HttpOnly만으로 키의 모든 JS 노출이 제거됐다고 설명하면 안 됩니다.
- 서버는 아직 쿠키로 인증하지 않습니다. 51강에서 getActor에 쿠키 읽기를 추가합니다.
- Secure·SameSite 명시 설정, CSRF 방어를 포함한 운영용 인증 체계를 완성한 코드는 아닙니다. 쿠키 기반 인증은 브라우저 자동 전송을 고려해야 합니다.

출처: [원본 049-2](https://github.com/jhs512/p-14181-2/tree/049-2), [강의 목차](https://www.slog.gg/p/14181).
