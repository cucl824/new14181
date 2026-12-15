# 099 · 119강: 관리자 URL 인가를 Security 설정으로 이동

## 이전 → 변경

관리자 컨트롤러마다 rq.getActor().isAdmin()을 확인하던 코드를 제거합니다. SecurityConfig의 /api/*/adm/** 규칙이 hasRole("ADMIN")으로 입구에서 제한합니다. 원본 119·119-2·119-3·119-4의 한 강 내 변경을 하나로 기록합니다.

## 흐름

인증 필터에서 신원·역할 등록 → Security 요청 인가 → 허용하면 컨트롤러. 익명 요청은 401-1, 로그인된 일반 회원은 403-1, 관리자만 컨트롤러에 도달합니다. 잘못된 자격 증명의 401-2/401-3은 앞의 인증 필터가 응답합니다.

## 순서와 경로

위에 먼저 일치한 요청 규칙이 적용됩니다. 관리자 제한을 /** permitAll보다 앞에 둡니다. /api/*/adm/**는 /api 뒤 한 경로 구간과 adm 아래 하위 경로를 의미합니다. 현재 v1뿐 아니라 같은 형태의 다음 버전에도 적용됩니다.

AuthenticationEntryPoint는 인증이 필요한 요청의 401 JSON, AccessDeniedHandler는 인증되었지만 권한이 없는 요청의 403 JSON을 담당합니다. 필터의 ServiceException 처리와는 오류 발생 위치가 다릅니다. 응답은 기존 resultCode·msg와 UTF-8을 유지합니다.

## 확인

익명 관리자 조회는 401·일반 회원은 403이며 두 경우 모두 MVC handler가 선택되지 않는지 확인합니다. 관리자 조회는 실제 관리자 컨트롤러에 도달합니다. 기존 거부 테스트의 컨트롤러 진입 기대는 제거하되 상태·본문 검증을 유지합니다. 작성자 인가는 계속 엔티티에서 처리합니다.

출처: [119강](https://www.slog.gg/p/14181), [원본 최종 119-4](https://github.com/jhs512/p-14181-2/tree/119-4), [요청 인가 공식 문서](https://docs.spring.io/spring-security/reference/servlet/authorization/authorize-http-requests.html).