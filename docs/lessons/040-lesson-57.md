# 040 · 57강: OpenAPI에 Bearer 입력 연결

## 이전 상태 → 이번 변경

Swagger는 쿠키로 호출할 수 있지만 수동 Bearer 입력 항목은 없었습니다. SpringDocConfig에 bearerAuth HTTP SecurityScheme을 추가하고 글·댓글·회원 컨트롤러에 같은 이름의 SecurityRequirement를 연결합니다.

## 설정의 의미

Authorize 입력값 → Swagger가 Authorization: Bearer <입력값> 생성 → API 요청 → 기존 Rq.getActor가 인증합니다. 입력칸에는 Bearer 접두사를 중복 입력하지 않고 키 값만 넣습니다.

SecurityRequirement는 OpenAPI 문서 설정이지 서버 접근을 막는 필터가 아닙니다. 클래스 수준으로 표시하므로 공개 조회도 문서에 인증 표시가 붙을 수 있지만, 실제 공개 API의 접근 정책은 바뀌지 않습니다. 로그인 API 자체도 키를 얻기 위한 공개 요청입니다.

## 원본 대비 표시 보완

원본 bearerFormat은 JWT지만 현재 57강의 서버는 UUID·샘플 API Key를 사용합니다. 표시를 API Key로 적어 아직 구현하지 않은 JWT와 혼동하지 않게 했습니다. bearerFormat은 안내용이며 서버의 인증 방식을 바꾸지 않습니다.

## 확인

전체 서버 테스트로 기존 인증·인가 계약이 유지됨을 확인합니다. 생성된 apiV1 OpenAPI 문서에서 bearerAuth의 http/bearer 정의와 글 작성 operation의 security 연결도 확인합니다.

출처: [원본 057~057-2](https://github.com/jhs512/p-14181-2/tree/057-2), [강의 목차](https://www.slog.gg/p/14181).
