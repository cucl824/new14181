# 104 · 126강: 공통 Ut.json.toString 유틸리티

## 이전 → 변경

필터와 SecurityConfig가 각각 ObjectMapper를 주입받던 구조에서 Ut.json.toString(object)을 호출하도록 옮깁니다. 변환 실패 시 기본값을 반환하는 오버로드를 추가합니다. 기존 JWT 유틸리티와 UTF-8 키 처리는 유지합니다.

## 이유와 경계

JSON 문자열 변환을 쓰는 곳의 반복 코드를 줄입니다. 이 강의의 Ut.json은 자체 ObjectMapper를 만드는 중간 단계이므로 Spring Boot 설정과 자동으로 같아지는 것은 아닙니다. 다음 127강에서 Boot의 mapper를 전달받도록 바꿉니다.

변환 실패 시 기본 오버로드는 null을 반환합니다. JSON null 문자열과 자바 null 반환은 다릅니다. 반환값이 반드시 유효 JSON인 계약으로 오해하지 않아야 합니다. 인증 오류 RsData가 정상 직렬화되는 경로와 실패 기본값 경로를 구분하여 확인합니다.

## 확인

한글·따옴표·줄바꿈이 보존되고 내부 statusCode가 본문에 노출되지 않는지 확인합니다. 직렬화 중 예외를 발생시키는 값은 지정한 기본값 또는 null을 반환하는지 테스트합니다. 기존 보안 오류 회귀 테스트도 유지합니다.

출처: [126강](https://www.slog.gg/p/14181), [원본 126](https://github.com/jhs512/p-14181-2/tree/126).