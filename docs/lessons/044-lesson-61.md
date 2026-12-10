# 044 · 61강: 현재 인증에서 DB 조회가 발생하는 지점

## 이전 상태 → 이번 학습

인증 코드는 그대로 두고 DB 조회 경로를 추적합니다. Rq.getActor는 입력을 선택한 뒤 MemberService.findByApiKey → MemberRepository.findByApiKey를 호출합니다. 공개 API가 아니라 인증을 요구하는 경로를 기준으로 읽습니다.

## 호출 흐름

`POST /posts → getActor → findByApiKey → SELECT member → write → INSERT post`

getActor에는 회원 조회 결과 캐시가 없습니다. 같은 함수가 한 요청에서 두 번 호출되면 조회 호출도 두 번 할 수 있습니다. 싱글턴 Rq는 같은 회원을 공유·저장하는 빈이 아니며 각 요청의 헤더·쿠키를 읽습니다.

## 직접 관찰하기

로컬에서 서버 로그를 보면서 공개 목록 조회와 인증 글 작성을 각각 실행합니다. Hibernate 로그에서 member의 api_key 조건 조회와 post 저장을 구분합니다. 초기 데이터 생성, 목록 조회, 연관 객체 로딩 쿼리는 별도이므로 전체 로그 줄 수를 인증 쿼리 수라고 세면 안 됩니다.

현재 설정은 바인딩 값까지 로그에 출력할 수 있습니다. 로컬 샘플 값으로만 확인하고 실제 API Key가 포함된 로그를 공유하지 않습니다.

## 왜 이 위치를 찾나

JWT 검증으로 어떤 조회를 줄이려는지 알려면 먼저 현재 호출 위치를 알아야 합니다. 75강에서도 임시 findById가 남으므로 ‘JWT를 도입하자마자 DB 조회 0회’라고 설명하지 않습니다.

확인: 현재 Rq·서비스·저장소 호출을 대조했습니다. 기존 헤더·쿠키 테스트는 키로 회원을 찾는 계약을 검증합니다. 새 서버 기능은 추가하지 않았습니다.

출처: [강의 61강](https://www.slog.gg/p/14181), 현재 코드 [Rq](../../src/main/java/com/back/global/rq/Rq.java).

요청 예제: [공개 조회와 두 회원의 인증 조회 비교](../../examples/http/auth-query-trace.http).
