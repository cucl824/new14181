# 042 · 59강: 쿠키 생성과 삭제의 공통 정책

## 이전 상태 → 이번 변경

setCookie와 deleteCookie가 각각 Path와 HttpOnly를 지정했습니다. 이제 deleteCookie는 setCookie(name, null)을 호출하고, setCookie 한 곳에서 null을 빈 문자열로 정리하고 빈 값이면 Max-Age=0을 적용합니다.

## 왜 공통화하나

쿠키 발급 경로를 바꿀 때 삭제 경로도 함께 바뀌어야 합니다. 두 함수에 정책이 흩어져 있으면 같은 쿠키가 삭제되지 않는 실수가 생길 수 있습니다. 정상 값 → 세션 쿠키, null·빈 값·공백 → 삭제 지시라는 계약을 한 곳에 모읍니다.

## 흐름

logout → deleteCookie → setCookie(name, null) → 빈 값 정리 → Path=/·HttpOnly·Max-Age=0 → 응답.

로그인의 정상 값은 Max-Age를 지정하지 않습니다. 이는 브라우저 세션 쿠키이며 서버 API Key 만료 설정이 아닙니다. 세션 복원 기능으로 쿠키가 복구될 수 있으므로 ‘탭 하나 닫으면 반드시 로그아웃’이라고 설명하면 안 됩니다.

## 확인

null·빈 문자열·공백 값의 삭제 계약과 정상 쿠키의 Max-Age=-1을 단위 테스트로 검증했습니다. 기존 로그인·로그아웃 API 테스트를 포함한 전체 검증도 유지합니다. 외부 응답의 로그인·로그아웃 의미는 55강과 같습니다.

출처: [원본 059](https://github.com/jhs512/p-14181-2/tree/059), [MDN 쿠키 수명](https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Headers/Set-Cookie).
