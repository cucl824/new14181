# 110 · 132강: Security 체인에서 CORS 처리

## 이전 → 변경

WebMvcConfig의 CORS 매핑을 제거하고 SecurityConfig에 CorsConfigurationSource를 등록합니다. Security의 cors 설정자가 이 소스를 사용하여 인증·인가보다 먼저 CORS를 처리합니다. 기존 필터의 중복 Servlet 등록 방지도 유지합니다.

| 설정 | 값 |
|---|---|
| 적용 경로 | /api/** |
| 허용 Origin | https://cdpn.io, http://localhost:3000 |
| 허용 메서드 | GET, POST, PUT, PATCH, DELETE, OPTIONS |
| 요청 헤더 | 전체 |
| 자격 증명 | 허용 |

## 흐름과 이유

브라우저의 사전 OPTIONS 요청에는 실제 인증 쿠키가 없을 수 있습니다. CORS가 허용 출처·메서드·헤더를 확인한 뒤 사전 응답을 만듭니다. 실제 API 요청은 CORS 처리 후 기존 토큰 인증·URL 인가를 거칩니다. CORS 허용이 인증 성공이나 관리자 권한 부여는 아닙니다.

허용되지 않은 Origin은 차단합니다. CORS는 브라우저의 교차 출처 읽기 정책이며 외부 클라이언트 전체에 대한 인증 수단으로 사용하지 않습니다. 쿠키 전송은 Secure·Domain·SameSite 및 브라우저 credentials 설정도 따로 충족해야 합니다. Strict 쿠키이므로 출처 허용만으로 cross-site 쿠키 전송이 가능해지는 것은 아닙니다.

원본처럼 Authorization 응답 헤더를 노출 헤더에 별도로 추가하지 않았습니다. 교차 출처 브라우저 코드가 재발급 헤더를 읽는 과정까지 완성한 설정이라고 설명하지 않습니다.

## 검증

- Java 174개·Node 23개 통과, 실행 jar 빌드 성공.
- 익명 사전 요청은 통과, 허용되지 않은 Origin·메서드는 거부.
- 허용 Origin의 실제 보호 API는 401 JSON과 CORS 헤더를 함께 반환.
- 유효한 관리자 자격 증명도 차단 Origin을 우회하지 못함.
- 임시 인증서의 HTTPS localhost에서 user1·user2 각각 실제 HTTP 23요청·28검증 통과.
- 추가 HTTPS 29검증: API 설명, CORS, 쿠키 속성·로그인·삭제, Boot NON_NULL 설정이 Ut 오류 응답에 적용됨을 확인.

Tomcat은 Max-Age=0 삭제 쿠키를 실제 응답에서 과거 Expires로 표현할 수 있습니다. 만료된 삭제 응답과 동일 도메인을 확인했습니다. 실행 보고서·인증 값·로컬 인증서는 커밋하지 않습니다. 기존 파일 DB 대신 메모리 H2를 사용했습니다.

출처: [132강](https://www.slog.gg/p/14181), [원본 132](https://github.com/jhs512/p-14181-2/tree/132), [Spring Security CORS](https://docs.spring.io/spring-security/reference/servlet/integrations/cors.html).