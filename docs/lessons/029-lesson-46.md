# 029 · 46강: HttpOnly는 쿠키의 JS 직접 읽기를 제한한다

## 이전 → 이번 실습

일반 쿠키는 document.cookie로 읽을 수 있었습니다. 이제 가상 Node 서버가 HttpOnly 쿠키를 Set-Cookie로 만들도록 하고, JavaScript에 보이는 쿠키와 서버가 받은 쿠키를 비교합니다. 실제 Spring 로그인 쿠키 구현은 48~49강에서 진행합니다.

## 확인

쿠키 실습 페이지에서 일반 가상 쿠키를 지우고 ‘HttpOnly 가상 쿠키 준비’를 누릅니다. JS로 보이는 쿠키에는 studyHttpOnly가 없지만 기본 fetch 결과에서 서버 수신은 true입니다. omit 요청에서는 false입니다.

HttpOnly 쿠키는 JavaScript가 같은 이름으로 생성하는 플래그가 아니라 서버가 응답에서 지정하는 속성입니다. 이 로컬 예제는 실제 자격 증명이 아닌 demo-only 값만 씁니다.

## 어떤 보호인가요?

HttpOnly는 document.cookie 같은 경로의 직접 읽기를 제한하지만 브라우저의 자동 전송은 유지합니다. XSS 실행 자체나 인증된 요청의 대리 실행까지 막지는 않습니다. 자동 전송에는 CSRF 관점의 별도 고려도 필요합니다. [MDN Set-Cookie 안내](https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Headers/Set-Cookie)를 참고합니다.

HttpOnly 여부와 쿠키 보관 기간은 별개입니다. Max-Age/Expires가 없으면 세션 쿠키이며 localStorage처럼 영구 보관이 보장되는 것은 아닙니다.

## 검증

브라우저에서 JS 표시 없음과 서버 수신 true를 함께 확인합니다. Node 서버 테스트는 실제 Set-Cookie에 HttpOnly와 Path=/가 포함되는지도 확인합니다.

참고: [46강](https://www.slog.gg/p/14181#46강).
