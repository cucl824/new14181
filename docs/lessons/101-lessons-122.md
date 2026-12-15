# 101 · 122강: 요청별 Rq에 회원을 보관하여 중복 인증 제거

## 이전 → 변경

필터와 Rq.getActor() 양쪽에 있던 JWT·API Key 검증 중복을 제거합니다. 필터만 검증하고 rq.setActor(member)로 결과를 저장합니다. Rq.getActor()는 저장한 Member를 반환하는 getter가 됩니다. Rq에 MemberService 의존성이 없어집니다.

## 왜 RequestScope인가

이전 Rq는 상태 없는 싱글턴이어서 현재 요청 프록시를 통해 헤더를 읽었습니다. 이제 actor라는 요청별 상태를 가지므로 @RequestScope가 필수입니다. 같은 프록시를 주입받아도 실제 대상 Rq는 요청마다 다릅니다. 싱글턴 actor 필드라면 다른 사용자의 정보가 덮어써질 수 있습니다.

## 최종 흐름

요청 → 필터가 키/JWT 검증·필요시 한 번 재발급 → Rq에 Member 저장 → SecurityUser/Authentication 등록 → URL 인증·ADMIN 인가 → 컨트롤러가 저장된 actor 재사용 → 작성자 인가·업무 처리.

보호 API에서 인증 정보가 없으면 Security가 401로 차단하므로 controller에서 null actor를 사용하지 않습니다. 공개 진입 API는 actor가 없을 수 있습니다. 내 정보 API가 최신 회원 정보를 DB에서 다시 읽는 것은 인증 중복과 목적이 다릅니다.

## 동작 차이

- 무효 JWT 재발급이 필터에서 한 번만 수행되어 accessToken 쿠키가 중복 생성되지 않습니다.
- Rq가 API Key 필수 검사를 따로 하지 않으므로 유효한 JWT 쿠키만으로도 보호 API 인증이 가능합니다.
- 헤더의 형식 자체는 여전히 Bearer apiKey accessToken입니다. JWT만 첫 값에 넣는 표준 Bearer 형식으로 바꾼 것은 아닙니다.
- 유효 JWT의 신원은 스냅샷이며 회원 존재·권한을 매번 DB에서 재검증하지 않습니다. 기존 JWT/키 폐기 정책은 변경하지 않았습니다.

## 테스트 이전과 최종 검증

Rq의 헤더·쿠키 인증 테스트를 FilterCredentialParsingTest·FilterTokenSelectionTest로 옮겨 유지했습니다. 자격 증명이 없을 때 필터가 actor 없이 위임하는 테스트와 Security가 보호 URL에서 401로 거부하는 테스트를 분리합니다. 유효 JWT 쿠키만의 동작 변화도 기대값에 반영했습니다.

Java 158개·Node 23개 통과, bootJar 성공. 요청당 accessToken 재발급 쿠키가 하나인지, 요청 종료 후 인증 정보가 정리되는지, 두 요청을 동시에 겹쳐 실행해도 actor가 섞이지 않는지 확인했습니다. 테스트용 메모리 H2를 사용하므로 기존 개발 파일 DB는 변경하지 않았습니다.

최종 HTTP 검증과 전체 인덱스는 README에 기록합니다. 123강 이후 코드는 적용하지 않았습니다.

출처: [122강](https://www.slog.gg/p/14181), [원본 122](https://github.com/jhs512/p-14181-2/tree/122), [인증 컨텍스트 보존](https://docs.spring.io/spring-security/reference/servlet/authentication/session-management.html).