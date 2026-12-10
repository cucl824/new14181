# 038 · 55강: HttpOnly 쿠키 로그아웃 구현

## 이전 상태 → 이번 변경

로그인 쿠키 발급만 있던 상태에 DELETE /api/v1/members/logout을 추가합니다. Rq.deleteCookie는 같은 이름·Path=/의 빈 쿠키에 Max-Age=0과 HttpOnly를 설정해 응답합니다.

## 왜 이렇게 삭제하나 / 흐름

HttpOnly 쿠키는 페이지 JavaScript로 읽거나 수정할 수 없습니다. 서버가 Set-Cookie 삭제 응답을 보내면 브라우저가 해당 쿠키를 지웁니다. 사용자는 브라우저 설정에서도 직접 쿠키를 지울 수 있으므로 ‘오직 백엔드만 삭제 가능’은 페이지 스크립트와 비교한 표현입니다.

로그아웃 요청 → 삭제용 Set-Cookie → 클라이언트 쿠키 저장소 정리 → 다음 쿠키 단독 인증은 401입니다. Path가 다르면 원래 쿠키가 남을 수 있어 발급과 같은 /를 사용합니다.

## 범위

DB의 API Key는 삭제·교체하지 않습니다. 누군가 기존 키를 알고 헤더로 보내면 여전히 인증됩니다. 모든 기기의 강제 로그아웃이나 키 폐기 API와 다릅니다. Postman은 성공한 로그아웃 뒤 컬렉션 변수도 비워 수동 헤더 키를 정리합니다.

## 확인

원본 API 테스트에서 값·Max-Age=0·Path·HttpOnly를 확인합니다. 별도 테스트는 로그아웃 뒤 기존 헤더 키가 유효함을 명시해 과도한 보안 설명을 방지합니다. 컬렉션은 로그아웃과 그 뒤 쿠키 단독 401을 추가합니다.

출처: [원본 055~055-2](https://github.com/jhs512/p-14181-2/tree/055-2), [쿠키 삭제 속성](https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Headers/Set-Cookie).
