# 031 · 48강: 로그인 성공 응답으로 apiKey 쿠키 발급

## 이전 상태 → 이번 변경

이전에는 로그인 JSON의 `data.apiKey`만 클라이언트가 저장했습니다. 이제 비밀번호가 일치한 뒤 `rq.setCookie("apiKey", member.getApiKey())`를 호출하여 응답에 Set-Cookie도 추가합니다. JSON 응답 구조는 유지합니다.

## 왜 Rq로 옮겼나

컨트롤러는 로그인 성공 여부를 판단하고, Rq는 HTTP 쿠키를 작성합니다. `HttpServletRequest`는 받은 요청, `HttpServletResponse`는 보낼 응답입니다. 싱글턴 Rq가 주입받는 요청·응답 접근 객체는 현재 요청에 연결되며, Rq 필드에 사용자별 상태를 저장하지 않습니다.

## 로그인 흐름

아이디 조회 → 비밀번호 비교 → 실패 시 401·쿠키 없음 → 성공 시 Rq.setCookie → Set-Cookie와 JSON 응답 → 클라이언트 쿠키 저장소.

`resp.addCookie(new Cookie(name, value))`를 공통 함수로 옮겨 다른 컨트롤러가 Servlet 쿠키 생성 코드를 반복하지 않게 했습니다. 요청 인증의 `getActor()`는 아직 헤더만 읽습니다. 쿠키 저장이 곧 쿠키 인증 지원을 뜻하지 않습니다.

## 직접 확인

- 로그인 성공 테스트: 쿠키 apiKey와 DB 회원의 apiKey가 같은지 검사.
- 기존 로그인 실패 테스트 강화: 없는 아이디·틀린 비밀번호는 Set-Cookie가 없음.
- Rq 직접 생성 단위 테스트: 새 응답 의존성을 MockHttpServletResponse로 공급.
- 전체 Java 테스트를 실행하여 요청 분리·글/댓글 인가·내 정보 보호도 함께 확인.

이 단계는 쿠키 발급의 최소 구현입니다. Path와 HttpOnly는 49강에서 추가합니다. 운영 배포 설정을 완성한 단계가 아닙니다.

출처: [원본 048~048-3의 최종 코드](https://github.com/jhs512/p-14181-2/tree/048-3). 원본의 테스트→구현→Rq 추출 흐름을 한 강의 커밋으로 묶었습니다.
