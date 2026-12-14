# 082 · 99강: 목표 구조와 현재 Security 설정 비교

## 이전 상태 → 이번 변경

SecurityFilterChain이 등록됐지만 현재는 permitAll로 기존 컨트롤러 인증·인가를 유지합니다.

미래의 인증 컨텍스트·경로별 권한 검사가 어디에 들어갈지 구분합니다.

## 왜 필요한가

라이브러리를 추가한 사실과 기존 인증 정보를 Security가 이해하는 것은 다릅니다.

## 동작 과정

커스텀 인증 → SecurityContext의 Authentication → 인가 필터 → 컨트롤러가 목표 흐름입니다.

## 확인과 범위

현재 설정과 기존 Rq.getActor·isAdmin 검사를 대조합니다. 아직 인증 객체를 등록한 것으로 설명하지 않습니다.

이번 요청은 112강까지입니다. SecurityContext 연결·SecurityUser 등 이후 강의 코드를 앞당겨 적용하지 않습니다.

출처: [강의 99강](https://www.slog.gg/p/14181). 원본 코드 변경이 없는 개념 강의로 설명과 확인 지점을 기록했습니다.
