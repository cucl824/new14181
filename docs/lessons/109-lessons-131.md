# 109 · 131강: Secure·SameSite·보관 기간 쿠키 설정

## 이전 → 변경

기존 HttpOnly·Path=/에 Secure, SameSite=Strict, Domain=localhost를 추가합니다. 정상 값은 Max-Age=31536000(365일), 빈 값은 Max-Age=0으로 삭제합니다. 생성·삭제의 도메인과 경로를 같게 유지합니다.

| 속성 | 의미 |
|---|---|
| HttpOnly | JavaScript의 직접 읽기 제한 |
| Secure | 보안 연결에서 전송하는 쿠키 |
| SameSite=Strict | cross-site 요청에서 전송 제한 |
| Domain=localhost, Path=/ | 강의의 로컬 도메인·경로 범위 |
| Max-Age=1년 | 브라우저 보관 기간, 토큰 유효 기간과 별개 |

## 구분할 점

쿠키를 1년 보관해도 JWT의 exp가 1년으로 늘어나지 않습니다. JWT는 기본 20분이며 만료 시 유효한 장기 API Key가 있으면 기존 로직으로 재발급합니다. API Key의 수명·폐기 정책을 새로 추가한 것은 아닙니다.

원본은 localhost 학습용 설정입니다. 127.0.0.1이나 배포 도메인에 같은 Domain을 그대로 쓰는 설정은 아닙니다. 브라우저의 localhost 처리 차이에 기대지 않고 최종 실제 요청은 임시 인증서의 HTTPS localhost로 검증합니다. 인증서·개인 키는 저장소에 넣지 않습니다.

SameSite는 CORS 허용과 별개입니다. 출처가 허용되어도 쿠키가 전송 조건을 충족하지 못할 수 있습니다. 일반 HTTP 기본 실행에서는 헤더 인증으로 실습할 수 있습니다.

## 확인

정상 쿠키의 1년 보관·Secure·Strict·도메인을 확인합니다. null·빈 문자열·공백 값은 같은 범위와 속성을 유지하면서 즉시 만료하는지 확인합니다. 실제 HTTPS 쿠키 로그인·로그아웃은 최종 검증에서 함께 확인합니다.

출처: [131강](https://www.slog.gg/p/14181), [원본 131](https://github.com/jhs512/p-14181-2/tree/131), [쿠키 속성](https://developer.mozilla.org/en-US/docs/Web/HTTP/Reference/Headers/Set-Cookie).