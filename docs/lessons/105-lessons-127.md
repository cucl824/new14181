# 105 · 127강: Boot의 JSON 설정을 유틸리티에도 적용

## 이전 → 변경

Ut.json이 자체 mapper를 생성하던 것을 제거하고, AppConfig가 주입받은 Boot ObjectMapper를 초기화 시 전달합니다. 원본 127의 Ut → AppConfig 직접 참조 중간안을 거쳐 127-2의 AppConfig → Ut 설정 방향을 적용합니다.

## 이유와 의존성

목적은 객체 하나의 메모리를 아끼는 것보다 같은 직렬화 설정·모듈·날짜 처리 규칙을 사용하는 것입니다. 애플리케이션 설정 계층이 일반 유틸리티를 초기화합니다. standard 패키지는 AppConfig나 Spring 컨테이너를 직접 찾지 않습니다.

Boot 시작 → mapper 주입 → @PostConstruct에서 Ut.json에 전달 → 오류 응답과 컨트롤러가 같은 설정 계열로 JSON화. 강의 구현은 정적 필드를 사용하므로 초기화가 필요하고, 독립 단위 테스트는 mapper를 직접 설정해야 합니다. 테스트가 바꾼 정적 값은 종료 후 복원합니다.

## 확인

Spring 컨텍스트가 포함된 전체 테스트와 독립 필터·JSON 테스트를 함께 실행합니다. 한글·이스케이프·내부 상태 비노출 계약을 유지합니다. 기존 isTest의 올바른 프로필 판정과 BCrypt 빈은 보존했습니다.

출처: [127강](https://www.slog.gg/p/14181), [원본 127-2](https://github.com/jhs512/p-14181-2/tree/127-2).