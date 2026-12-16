# 107 · 129강: 사용하지 않는 Security 기능 명시적 해제

## 이전 → 변경

기존 CSRF 해제에 formLogin·logout·httpBasic·sessionManagement 설정자의 disable을 명시합니다. 이 예제의 로그인·로그아웃은 직접 만든 /api/v1/members 경로를 사용하고, 매 요청 인증은 커스텀 필터가 담당합니다.

## 이유와 범위

기본 로그인 페이지·폼 인증·HTTP Basic·Security 기본 로그아웃에 의존하지 않는다는 설계 의도를 드러냅니다. 기존 직접 만든 API 로그인과 쿠키 삭제 API는 그대로 작동합니다. 인증 오류는 리다이렉트 대신 JSON입니다.

sessionManagement.disable()은 SessionCreationPolicy.STATELESS를 지정하는 것과 동일하지 않습니다. 이 변경만으로 모든 HTTP 세션 생성 가능성이 사라진다고 설명하지 않습니다. 현재 컨텍스트를 세션에 명시적으로 저장하는 코드는 없고, API 요청마다 키·JWT를 검증합니다.

## 확인

기본 /login·/logout 화면이 생성되지 않는지, 보호 API가 Location·WWW-Authenticate 없이 401 JSON을 주는지, 직접 만든 로그아웃 API는 작동하는지 확인합니다. 기존 인증·권한·작성자 규칙을 유지합니다.

출처: [129강](https://www.slog.gg/p/14181), [원본 129](https://github.com/jhs512/p-14181-2/tree/129).