# 027 · 44강: 쿠키는 전송 조건이 맞으면 자동 첨부된다

## 이전 → 이번 실습

localStorage는 코드가 읽어 헤더에 넣어야 했습니다. 쿠키는 브라우저가 저장하고, 전송 조건에 맞는 요청에 Cookie 헤더를 붙입니다. 로컬 예제에 쿠키 준비·기본 fetch·쿠키 제외 요청을 추가했습니다.

```powershell
node examples/browser/server.cjs
```

http://127.0.0.1:18181/cookies.html 에서 ‘가상 쿠키 준비’ 후 기본 요청과 쿠키 제외 요청을 비교합니다. 기본 요청에는 가상 쿠키가 전달되고 credentials: omit 요청에는 전달되지 않습니다. 서버는 이 가상 쿠키를 받았는지만 반환하며 다른 쿠키나 실제 인증 정보는 반사하지 않습니다.

## ‘모든 요청에 무조건’은 아닙니다

fetch의 기본 credentials는 same-origin입니다. 다른 출처 요청에는 include 설정이 필요할 수 있지만, 그것만으로 Domain·Path·Secure·SameSite 및 브라우저 정책이나 서버 CORS 조건을 무시할 수는 없습니다. [MDN credentials](https://developer.mozilla.org/en-US/docs/Web/API/Request/credentials)를 참고합니다.

브라우저는 Cookie 헤더를 관리합니다. 일반 브라우저 JavaScript가 임의 Cookie 헤더를 직접 조립해서 보내는 방식과 구분합니다.

## 자동 전송과 서버 인증도 별개

쿠키가 전송돼도 서버가 그 쿠키에서 API Key를 읽어 검증해야 인증됩니다. 현재 Spring 서버는 아직 Authorization만 읽습니다. 48~49강에서 쿠키를 만들고 51강에서 인증 입력으로 읽도록 확장합니다.

참고: [44강](https://www.slog.gg/p/14181#44강). Node 예제 서버의 쿠키는 학습용 가상 값입니다.
