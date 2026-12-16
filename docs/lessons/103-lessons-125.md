# 103 · 125강: 주입받은 ObjectMapper로 오류 JSON 생성

## 이전 → 변경

필터에서는 직접 만든 JsonMapper를, Security의 401·403 처리에서는 JSON 문자열을 사용했습니다. 이제 둘 다 Spring이 주입한 ObjectMapper로 RsData를 직렬화합니다. 원본 125·125-2·125-3을 하나의 강의 커밋으로 정리합니다.

## 이유와 흐름

인증·인가 오류 → RsData 생성 → HTTP 상태·UTF-8 설정 → objectMapper.writeValueAsString → 응답. 따옴표·줄바꿈을 안전하게 표현하고 공통 응답 객체의 JSON 규칙을 따릅니다. 이전부터 보완한 JSON 이스케이프와 이미 커밋된 응답 보호는 유지합니다.

statusCode는 @JsonIgnore이므로 본문에 노출되지 않습니다. null 포함 설정에 따라 data:null이 생길 수 있지만 resultCode·msg와 HTTP 상태 계약은 유지됩니다. 필터 테스트에는 명시적인 mapper를 전달하여 생성자 의존성 변경을 반영했습니다.

## 확인

Bearer 형식이 아닌 헤더의 원본 회귀 테스트를 추가했습니다. 기존 한글·따옴표·줄바꿈 응답 테스트와 실제 Security 401·403 테스트를 함께 실행합니다.

출처: [125강](https://www.slog.gg/p/14181), [원본 125-3](https://github.com/jhs512/p-14181-2/tree/125-3).