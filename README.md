# new14181

Spring Boot 회원가입·API Key/쿠키/JWT 인증·작성자 인가를 **18~132강**까지 단계별로 학습합니다.

[강의 목차](https://www.slog.gg/p/14181) · [원본 저장소](https://github.com/jhs512/p-14181-2) · [시작 코드: 원본 태그 015](https://github.com/jhs512/p-14181-2/tree/015)

원본 `015`(`3ffaf596c1924044f5b94f58c9bce7e9e608ade0`) 이력을 유지하고 그 뒤에 학습 커밋 `001`~`110`을 쌓았습니다. 커밋 제목의 학습 번호와 원본 강의 태그 번호는 별개입니다. 서버 변경은 해당 강의 원본을 참고하고, 설명·실패 경로 테스트·Postman 실습 파일을 함께 기록합니다.

## 학습 순서

각 문서는 **이전 상태 → 이번 변경 → 이유와 요청 흐름 → 직접 확인** 순서로 읽습니다. 커밋 본문에도 변경 차이와 검증 결과가 있습니다.

| 커밋 | 강의 | 핵심 변화 | 설명 |
|---|---|---|---|
| 001 | 18강 | 회원가입 API와 요청/응답 DTO | [회원가입](docs/lessons/001-lesson-18.md) |
| 002 | 19강 | 중복 가입 검사를 서비스로 이동 | [서비스 책임](docs/lessons/002-lesson-19.md) |
| 003 | 20강 | 로그인 후 DB의 API Key 반환 | [로그인](docs/lessons/003-lesson-20.md) |
| 004 | 21강 | Postman 컬렉션 변수 | [변수 재사용](docs/lessons/004-lesson-21.md) |
| 005 | 22강 | 로그인 응답으로 API Key 자동 저장 | [자동 갱신](docs/lessons/005-lesson-22.md) |
| 006 | 23강 | 쿼리 대신 Authorization 헤더 | [헤더 인증](docs/lessons/006-lesson-23.md) |
| 007 | 24강 | Postman Bearer Token 설정 | [Bearer 설정](docs/lessons/007-lesson-24.md) |
| 008 | 25강 | 필수 헤더 누락의 공통 오류 응답 | [예외 처리](docs/lessons/008-lesson-25.md) |
| 009 | 26강 | 컬렉션→폴더→요청 인증 상속 | [인증 상속](docs/lessons/009-lesson-26.md) |
| 010 | 27강 | 작성자만 글 수정 | [수정 인가](docs/lessons/010-lesson-27.md) |
| 011 | 28강 | 작성자만 글 삭제 | [삭제 인가](docs/lessons/011-lesson-28.md) |
| 012 | 29강 | 인증한 회원이 댓글 작성자 | [댓글 작성](docs/lessons/012-lesson-29.md) |
| 013 | 30강 | 댓글 작성자만 수정·삭제 | [댓글 인가](docs/lessons/013-lesson-30.md) |
| 014 | 31강 | 요청 스코프 Rq 빈 준비 | [Rq 도입](docs/lessons/014-lesson-31.md) |
| 015 | 32강 | 같은 요청에서 Rq 대상 재사용 | [요청 수명](docs/lessons/015-lesson-32.md) |
| 016 | 33강 | 인증 해석 중복을 Rq.getActor로 이동 | [공통화](docs/lessons/016-lesson-33.md) |
| 017 | 34강 | Rq·컨트롤러·서비스 책임 구분 | [전체 정리](docs/lessons/017-lesson-34.md) |
| 018 | 35강 | 상태 없는 Rq는 싱글턴으로 사용할 수 있다 | [설명](docs/lessons/018-lesson-35.md) |
| 019 | 36강 | 인가 규칙을 엔티티로 이동 | [설명](docs/lessons/019-lesson-36.md) |
| 020 | 37강 | 무인증 글 작성 거부를 테스트로 고정 | [설명](docs/lessons/020-lesson-37.md) |
| 021 | 38강 | 글 인증·인가 실패를 구분해 검증 | [설명](docs/lessons/021-lesson-38.md) |
| 022 | 39강 | 댓글 인가 실패를 HTTP 계약으로 검증 | [설명](docs/lessons/022-lesson-39.md) |
| 023 | 40강 | 인증한 내 정보 조회 API | [설명](docs/lessons/023-lesson-40.md) |
| 024 | 41강 | 변수와 localStorage의 수명 | [설명](docs/lessons/024-lesson-41.md) |
| 025 | 42강 | XSS와 안전한 텍스트 출력 | [설명](docs/lessons/025-lesson-42.md) |
| 026 | 43강 | XSS로 인증 정보가 읽히는 원리 | [설명](docs/lessons/026-lesson-43.md) |
| 027 | 44강 | 쿠키는 전송 조건이 맞으면 자동 첨부된다 | [설명](docs/lessons/027-lesson-44.md) |
| 028 | 45강 | 쿠키 생성·확인·폼/fetch 전송 실습 | [설명](docs/lessons/028-lesson-45.md) |
| 029 | 46강 | HttpOnly는 쿠키의 JS 직접 읽기를 제한한다 | [설명](docs/lessons/029-lesson-46.md) |
| 030 | 47강 | 같은 API에 인증 정보를 전달하는 두 방법 | [설명](docs/lessons/030-lesson-47.md) |
| 031 | 48강 | 로그인 성공 응답으로 apiKey 쿠키 발급 | [설명](docs/lessons/031-lesson-48.md) |
| 032 | 49강 | apiKey 쿠키에 Path와 HttpOnly 설정 | [설명](docs/lessons/032-lesson-49.md) |
| 033 | 50강 | 쿠키가 다음 요청에 동행하는 것 확인 | [설명](docs/lessons/033-lesson-50.md) |
| 034 | 51강 | Authorization 또는 apiKey 쿠키로 인증 | [설명](docs/lessons/034-lesson-51.md) |
| 035 | 52강 | 인증 흐름과 HTTP 값 읽기를 분리 | [설명](docs/lessons/035-lesson-52.md) |
| 036 | 53강 | 샘플 회원의 API Key를 이름으로 고정 | [설명](docs/lessons/036-lesson-53.md) |
| 037 | 54강 | 샘플 키 고정을 운영 환경에서 제외 | [설명](docs/lessons/037-lesson-54.md) |
| 038 | 55강 | HttpOnly 쿠키 로그아웃 구현 | [설명](docs/lessons/038-lesson-55.md) |
| 039 | 56강 | Swagger에서 쿠키 로그인·로그아웃 실습 | [설명](docs/lessons/039-lesson-56.md) |
| 040 | 57강 | OpenAPI에 Bearer 입력 연결 | [설명](docs/lessons/040-lesson-57.md) |
| 041 | 58강 | 글 작성의 인증 흐름을 끝까지 따라가기 | [설명](docs/lessons/041-lesson-58.md) |
| 042 | 59강 | 쿠키 생성과 삭제의 공통 정책 | [설명](docs/lessons/042-lesson-59.md) |
| 043 | 60강 | API Key와 Access Token의 역할 분리 계획 | [설명](docs/lessons/043-lesson-60.md) |
| 044 | 61강 | 현재 인증에서 DB 조회가 발생하는 지점 | [설명](docs/lessons/044-lesson-61.md) |
| 045 | 62강 | API Key 조회와 JWT 검증의 선택 기준 | [설명](docs/lessons/045-lesson-62.md) |
| 046 | 63강 | 데이터와 서명으로 위조를 판별 | [설명](docs/lessons/046-lesson-63.md) |
| 047 | 64강 | JJWT와 AuthTokenService 뼈대 | [설명](docs/lessons/047-lesson-64.md) |
| 048 | 65강 | JJWT로 서명 JWT 생성 | [설명](docs/lessons/048-lesson-65.md) |
| 049 | 66강 | JWT 생성 중복을 Ut.jwt.toString으로 추출 | [설명](docs/lessons/049-lesson-66.md) |
| 050 | 67강 | Access Token에는 어떤 회원 정보를 담나 | [설명](docs/lessons/050-lesson-67.md) |
| 051 | 68강 | 회원 정보로 Access Token 생성 | [설명](docs/lessons/051-lesson-68.md) |
| 052 | 69강 | JWT를 검증한 뒤 payload 추출 | [설명](docs/lessons/052-lesson-69.md) |
| 053 | 70강 | JWT 검증을 Ut.jwt.isValid로 공통화 | [설명](docs/lessons/053-lesson-70.md) |
| 054 | 71강 | 검증된 JWT payload를 Map으로 반환 | [설명](docs/lessons/054-lesson-71.md) |
| 055 | 72강 | JWT를 회원 payload로 해석하는 서비스 | [설명](docs/lessons/055-lesson-72.md) |
| 056 | 73강 | JWT 키와 만료 기간을 설정으로 이동 | [설명](docs/lessons/056-lesson-73.md) |
| 057 | 74강 | 로그인 성공 시 Access Token도 발급 | [설명](docs/lessons/057-lesson-74.md) |
| 058 | 75강 | Access Token 우선 인증과 API Key fallback | [설명](docs/lessons/058-lesson-75.md) |
| 059 | 76강 | 75강까지의 JWT 인증 구조 정리 | [설명](docs/lessons/059-lesson-76.md) |
| 060 | 77강 | 탈취된 Access Token의 위험과 짧은 만료 | [설명](docs/lessons/060-lesson-77.md) |
| 061 | 78강 | Refresh Token이 필요한 이유 | [설명](docs/lessons/061-lesson-78.md) |
| 062 | 79강 | 재발급 근거는 필요할 때만 조회 | [설명](docs/lessons/062-lesson-79.md) |
| 063 | 80강 | Access Token과 장기 API Key의 비교 | [설명](docs/lessons/063-lesson-80.md) |
| 064 | 81강 | 잘못된 API Key와 유효한 JWT의 우선순위 | [설명](docs/lessons/064-lesson-81.md) |
| 065 | 82강 | JWT 인증에 남은 findById 조회 찾기 | [설명](docs/lessons/065-lesson-82.md) |
| 066 | 83강 | 중첩된 REQUIRED 트랜잭션의 의미 | [설명](docs/lessons/066-lesson-83.md) |
| 067 | 84강 | JWT claims로 인증 회원 스냅샷 생성 | [설명](docs/lessons/067-lesson-84.md) |
| 068 | 85강 | 글 작성 응답의 이름을 위해 회원 조회 | [설명](docs/lessons/068-lesson-85.md) |
| 069 | 86강 | 이름을 JWT claims에 포함 | [설명](docs/lessons/069-lesson-86.md) |
| 070 | 87강 | 내 정보는 DB의 최신 값 조회 | [설명](docs/lessons/070-lesson-87.md) |
| 071 | 88강 | 무효 Access Token을 API Key로 재발급 | [설명](docs/lessons/071-lesson-88.md) |
| 072 | 89강 | 만료된 JWT의 실제 재발급 확인 | [설명](docs/lessons/072-lesson-89.md) |
| 073 | 90강 | 관리자용 회원 목록 API와 DTO | [설명](docs/lessons/073-lesson-90.md) |
| 074 | 91강 | 내 정보 응답 간소화와 username 추가 | [설명](docs/lessons/074-lesson-91.md) |
| 075 | 92강 | 관리자용 회원 상세 API | [설명](docs/lessons/075-lesson-92.md) |
| 076 | 93강 | 관리자 역할 검사 | [설명](docs/lessons/076-lesson-93.md) |
| 077 | 94강 | 관리자 게시물 통계 API | [설명](docs/lessons/077-lesson-94.md) |
| 078 | 95강 | 요청 입구에서 공통 검사를 하는 이유 | [설명](docs/lessons/078-lesson-95.md) |
| 079 | 96강 | Security 기본 동작 관찰 | [설명](docs/lessons/079-lesson-96.md) |
| 080 | 97강 | 기존 API로 연결하는 학습용 Security 설정 | [설명](docs/lessons/080-lesson-97.md) |
| 081 | 98강 | REST API·쿠키·CSRF와 SameSite | [설명](docs/lessons/081-lesson-98.md) |
| 082 | 99강 | 목표 구조와 현재 Security 설정 비교 | [설명](docs/lessons/082-lesson-99.md) |
| 083 | 100강 | Security 필터가 컨트롤러보다 앞에서 작동하는 이유 | [설명](docs/lessons/083-lesson-100.md) |
| 084 | 101강 | 기존 인증과 Security의 인증 상태를 연결해야 하는 이유 | [설명](docs/lessons/084-lesson-101.md) |
| 085 | 102강 | 인증 처리와 최종 인가 필터의 역할 | [설명](docs/lessons/085-lesson-102.md) |
| 086 | 103강 | 서버 렌더링 로그인과 REST 토큰 로그인의 차이 | [설명](docs/lessons/086-lesson-103.md) |
| 087 | 104강 | BCrypt 비밀번호 저장·검증 | [설명](docs/lessons/087-lesson-104.md) |
| 088 | 105강 | 보안 체인에 커스텀 필터 추가 | [설명](docs/lessons/088-lesson-105.md) |
| 089 | 106강 | 개발용 DEBUG 범위와 비밀 값 로그 | [설명](docs/lessons/089-lesson-106.md) |
| 090 | 107강 | 필터의 체인 진행 실험 | [설명](docs/lessons/090-lesson-107.md) |
| 091 | 108강 | 공개 진입점 제외와 인증 값 추출 | [설명](docs/lessons/091-lesson-108.md) |
| 092 | 109강 | 순환 참조의 의존성 고리 풀기 | [설명](docs/lessons/092-lesson-109.md) |
| 093 | 110강 | 인증 정보가 없는 요청도 필터 통과 | [설명](docs/lessons/093-lesson-110.md) |
| 094 | 111강 | 필터에서 인증 정보 검증과 토큰 갱신 | [설명](docs/lessons/094-lesson-111.md) |
| 095 | 112강 | 필터 인증 예외를 JSON으로 응답 | [설명](docs/lessons/095-lesson-112.md) |
| 096 | 113~114강 | 필터 순서와 SecurityContext 인증 등록 | [설명](docs/lessons/096-lessons-113-114.md) |
| 097 | 115~117강 | SecurityUser와 인증·인가 책임 | [설명](docs/lessons/097-lessons-115-117.md) |
| 098 | 118강 | 관리자 역할 전달 | [설명](docs/lessons/098-lessons-118.md) |
| 099 | 119강 | 관리자 URL 인가를 Security로 이동 | [설명](docs/lessons/099-lessons-119.md) |
| 100 | 120~121강 | 공개·인증 경로와 상세 조회 복구 | [설명](docs/lessons/100-lessons-120-121.md) |
| 101 | 122강 | 요청 범위 Rq와 인증 중복 제거 | [설명](docs/lessons/101-lessons-122.md) |
| 102 | 123~124강 | Principal에서 회원 복원·요청 컨텍스트 | [설명](docs/lessons/102-lessons-123-124.md) |
| 103 | 125강 | 주입받은 mapper로 보안 오류 JSON 통일 | [설명](docs/lessons/103-lessons-125.md) |
| 104 | 126강 | 공통 JSON 유틸리티 | [설명](docs/lessons/104-lessons-126.md) |
| 105 | 127강 | Boot mapper 설정 공유 | [설명](docs/lessons/105-lessons-127.md) |
| 106 | 128강 | API 설명·트랜잭션 확인 | [설명](docs/lessons/106-lessons-128.md) |
| 107 | 129강 | 기본 로그인·인증 기능 명시적 해제 | [설명](docs/lessons/107-lessons-129.md) |
| 108 | 130강 | WithUserDetails 테스트 인증 | [설명](docs/lessons/108-lessons-130.md) |
| 109 | 131강 | Secure·SameSite·지속 쿠키 | [설명](docs/lessons/109-lessons-131.md) |
| 110 | 132강 | Security CORS와 사전 요청 | [설명](docs/lessons/110-lessons-132.md) |

코드 변경이 없는 개념 강의는 설명·브라우저 실습·요청 예제로 기록했습니다. 이번 113~122강은 관련 설명·최종 코드 차이를 기준으로 6개 커밋으로 묶었습니다. 이번 123~132강은 123~124강을 묶어 9개 커밋으로 기록했습니다. 최신 파일은 132강 완료 상태입니다. 과거 문서는 당시 구현을 설명하므로 해당 학습 커밋의 파일과 함께 읽습니다.

```powershell
git log --oneline
git show <확인할-커밋>
git diff <이전-커밋> <이번-커밋>
```

## 실행

JDK 25와 저장소에 포함된 Gradle Wrapper를 사용합니다.

```powershell
.\gradlew.bat test
.\gradlew.bat bootRun --args="--spring.profiles.active=test"
```

기본 주소는 `http://localhost:8080`, Swagger UI는 `http://localhost:8080/swagger-ui/index.html`입니다. 포트가 사용 중이면 다음처럼 변경합니다.

```powershell
.\gradlew.bat bootRun --args="--spring.profiles.active=test --server.port=8082"
```

개발 프로필은 프로젝트 폴더의 H2 파일 `db_dev.mv.db`, 테스트 프로필은 메모리 H2를 사용합니다. 초기 실습 회원은 `user1`, `user2`, `user3`이고 비밀번호는 `1234`입니다. 이 값들은 강의의 로컬 실습용 데이터입니다.

## 132강 현재 인증 흐름

회원가입 비밀번호는 BCrypt 해시로 저장합니다. 로그인은 matches로 확인하고 DB API Key와 서명 JWT를 JSON·HttpOnly 쿠키로 반환합니다. JWT에는 id·username·name·iat·exp를 담으며 password·API Key는 넣지 않습니다.

```mermaid
sequenceDiagram
    participant C as 클라이언트
    participant F as 인증 필터
    participant S as Spring Security
    participant R as Rq / SecurityContext
    participant A as 컨트롤러
    C->>F: API 요청 + 헤더 또는 쿠키
    Note over F: 키·JWT가 있으면 검증, 무효이면 JSON 401
    opt 자격 증명 검증 성공
        F->>S: SecurityUser·Authentication 등록
    end
    F->>S: 다음 필터 진행
    Note over S: 공개 허용 / 인증 필요 / ADMIN 역할 검사
    alt 인증 또는 역할 부족
        S-->>C: JSON 401 또는 403
    else 접근 허용
        S->>A: 컨트롤러 실행
        A->>R: principal에서 Member 스냅샷 복원
        Note over A: 작성자 인가·최신 데이터 조회·업무 처리
        A-->>C: 결과 응답
    end
```

유효 JWT는 회원 DB 조회 없이 인증 스냅샷을 만듭니다. 내 정보처럼 최신성이 필요하면 DB를 조회합니다. JWT가 전달됐지만 무효·만료면 API Key로 회원을 찾고 새 JWT를 accessToken 쿠키와 Authorization 응답 헤더에 담습니다. JWT가 아예 없는 키 전용 요청은 이 재발급 분기에 들어가지 않습니다.

토큰 검증은 CustomAuthenticationFilter, URL 인가는 Spring Security가 담당합니다. SecurityUser에 id·username·name·권한을 담고, 관리자에게 ROLE_ADMIN을 부여합니다. 관리자 컨트롤러의 반복 역할 검사를 제거했습니다. 글·댓글 작성자 인가는 계속 엔티티에서 확인합니다.

Rq는 상태 없는 싱글턴입니다. getActor()는 SecurityContext의 SecurityUser에서 새 Member 스냅샷을 복원합니다. actor 필드와 RequestScope는 제거했으며 토큰 검증·회원 DB 조회를 다시 수행하지 않습니다. 내 정보 API의 최신 데이터 조회는 별도입니다. 컨텍스트를 세션 저장소에 명시적으로 저장하는 코드는 없고, 다음 API 요청도 자격 증명을 검증합니다.

## 전달·권한·설정

| 항목 | 현재 계약 |
|---|---|
| 헤더 | Authorization: Bearer apiKey accessToken, JWT 생략 가능 |
| 쿠키 | apiKey·accessToken, HttpOnly·Secure·SameSite=Strict·Path=/·Domain=localhost, 정상 값 1년·삭제 0초 |
| 선택 순서 | 비어 있지 않은 Authorization 우선. 실패한 헤더를 쿠키로 우회하지 않음 |
| JWT 우선 | 유효 JWT면 그 회원을 사용, API Key의 DB 검증 생략 |
| 현재 Rq | principal에서 회원 복원. 인증은 필터에서 한 번 처리 |
| 관리자 | system/admin → ROLE_ADMIN, 관리자 URL은 hasRole("ADMIN") |
| 작성자 | 해당 글·댓글 작성자만 수정·삭제 |
| JWT_SECRET_KEY | 운영 환경변수, dev/test에는 공개 학습 기본값 |
| ACCESS_TOKEN_TTL_SECONDS | 기본 1200초, 활동으로 연장되지 않는 고정 exp |
| API Key | 일반 회원 UUID, 비운영 샘플 5명은 username |
| 로그아웃 | 두 쿠키 삭제. DB 키·이미 발급된 JWT 자체는 폐기하지 않음 |

헤더는 강의용 두 값 복합 형식이며 일반적인 JWT 단독 Bearer와 다릅니다. 필터가 유효한 accessToken 쿠키만 받은 경우도 인증할 수 있습니다. 헤더에서 JWT만 Bearer 뒤 첫 값으로 보내면 API Key로 해석되므로 JWT 단독 헤더 형식을 추가한 것은 아닙니다. Postman·Swagger에서는 키 다음 JWT 순서로 보냅니다. 재발급 Authorization 응답은 Bearer 접두사 없는 JWT 원문입니다.

HttpOnly여도 로그인 JSON에는 두 인증 값이 있습니다. 쿠키의 1년 보관과 JWT의 기본 20분 만료는 별개입니다. 만료 JWT는 유효한 장기 API Key가 있으면 기존 로직으로 재발급됩니다. 장기 키 회전·재사용 탐지·표준 refresh endpoint는 완성하지 않았습니다. 폼 로그인·HTTP Basic·Security 기본 로그아웃·sessionManagement 설정자는 명시적으로 해제했습니다. sessionManagement.disable() 자체를 STATELESS 정책과 같다고 보지는 않습니다. CSRF 해제·H2 허용은 학습용 설정이며 인증 쿠키의 운영 보안 정책을 완성한 것은 아닙니다.


로컬 HTTPS 실습은 다음처럼 실행합니다. build의 인증서는 로컬 테스트용이며 Git에서 제외됩니다. `--insecure`는 아래 자체 서명 localhost 인증서를 검증할 때만 사용합니다.

```powershell
if (!(Test-Path build/local-learning.p12)) {
    New-Item -ItemType Directory -Force build | Out-Null
    & "$env:JAVA_HOME/bin/keytool.exe" -genkeypair -alias local-learning -keyalg RSA -keysize 2048 -validity 2 -dname "CN=localhost" -ext "SAN=dns:localhost,ip:127.0.0.1" -storetype PKCS12 -keystore build/local-learning.p12 -storepass local-learning-only -noprompt
}
.\gradlew.bat bootRun --args="--spring.profiles.active=test --server.port=8443 --server.ssl.enabled=true --server.ssl.key-store=file:./build/local-learning.p12 --server.ssl.key-store-password=local-learning-only"
```

## JSON·문서·테스트 인증

오류 응답은 Ut.json.toString(RsData)으로 변환합니다. AppConfig가 Boot의 ObjectMapper를 초기화 시 전달하므로 유틸리티가 Spring을 직접 참조하지 않으며 애플리케이션 직렬화 설정을 공유합니다. 내부 statusCode는 JSON에서 숨깁니다. 유틸리티의 변환 실패 기본값은 null일 수 있어 정상 JSON과 구분합니다.

회원·관리자 API에는 Operation 설명을 보완했고 쓰기/조회 트랜잭션을 확인했습니다. 업무 테스트는 WithUserDetails → CustomUserDetailsService → SecurityUser로 인증 상태를 준비합니다. 실제 API Key·JWT 검증 테스트와 HTTP 로그인 실습은 그대로 유지합니다. 테스트 인증 준비가 실제 로그인 API를 호출하는 것은 아닙니다.

## 쿠키와 CORS 실습 범위

131강 쿠키는 원본처럼 localhost 도메인의 학습용 설정입니다. HTTPS localhost에서 검증했고, IP 주소·배포 도메인에 그대로 적용하는 설정은 아닙니다. HTTPS 검증에는 일회성 로컬 인증서를 사용하고 커밋하지 않았습니다. 기본 HTTP 실행에서는 Authorization 헤더로 실습할 수 있습니다.

132강은 /api/** CORS를 Security 체인에서 처리하며 MVC의 중복 설정을 제거했습니다. 허용 출처는 https://cdpn.io 및 http://localhost:3000, 메서드는 GET·POST·PUT·PATCH·DELETE·OPTIONS, 요청 헤더는 전체, credentials는 허용입니다. 사전 OPTIONS 요청은 자격 증명 없이 처리하고, 실제 보호 API는 이후 인증·인가를 적용합니다.

CORS 허용과 SameSite 쿠키 전송은 별개입니다. Strict 쿠키는 cross-site 요청에서 제한되며, 브라우저 쿠키 호출은 credentials 설정도 필요합니다. 현재 CORS는 Authorization 응답 헤더를 exposedHeaders에 추가하지 않았으므로 교차 출처 JavaScript에서 재발급 헤더를 읽는 단계까지 완성한 것은 아닙니다.

## API 응답

| API | 접근·응답 |
|---|---|
| POST /api/v1/members | 공개 가입, RsData |
| POST /api/v1/members/login | 공개 로그인, RsData의 item·두 인증 값 |
| DELETE /api/v1/members/logout | 공개 쿠키 삭제 응답 |
| GET /api/v1/members/me | 인증·DB 최신 회원, username 포함 DTO 직접 응답 |
| GET /api/v1/adm/members[/{id}] | 관리자만, DTO 배열/단건 직접 응답 |
| GET /api/v1/adm/posts/count | 관리자만, {all: 전체 글 수} |
| GET /api/v1/posts[/{id}] | 공개 조회 |
| POST /api/v1/posts | 인증 회원 |
| PUT/DELETE /api/v1/posts/{id} | 글 작성자 |
| GET /api/v1/posts/{postId}/comments[/{id}] | 공개 댓글 조회 |
| POST /api/v1/posts/{postId}/comments | 인증 회원 |
| PUT/DELETE /api/v1/posts/{postId}/comments/{id} | 댓글 작성자 |

`[/{id}]`는 목록·상세 축약 표기입니다. 공개 조회도 잘못된 인증 정보를 명시해서 보내면 필터가 401로 거부할 수 있습니다. 인증 정보 없는 공개 요청은 통과합니다. 오류는 resultCode·msg JSON, 인증 실패 401·권한 부족 403·없는 데이터 404입니다. 필터 오류도 UTF-8 JSON으로 처리합니다.

## 실행·데이터

위 실행 예제는 test 프로필의 새 메모리 H2를 사용합니다. 기존 dev 파일 DB는 삭제하지 않았습니다. 104강 이전 평문 비밀번호가 남은 파일은 BCrypt 저장 방식과 자동 호환되지 않으므로 별도 백업·마이그레이션이 필요합니다. 메모리 실습은 기존 파일을 건드리지 않습니다. 새 가입·로그인은 원문을 저장하지 않고 BCrypt encode/matches를 사용합니다.

dev 프로필 기본 파일은 db_dev.mv.db입니다. 초기 샘플 user1·user2·user3·admin의 로컬 비밀번호는 1234입니다. 운영 자격 증명으로 사용하는 값은 아닙니다. SQL 바인딩 로그는 인증 값 노출을 피하도록 끄고 dev/test의 요청 흐름 DEBUG만 제한적으로 켭니다.

## 실습과 검증

Postman 컬렉션은 로그인 두 값 저장, 응답 JWT 재발급 갱신, 로그아웃 후 삭제를 수행합니다. 공유 인증 변수는 비워 둡니다. 일반 회원의 관리자 거부·관리자 목록/상세/404/통계까지 포함합니다. No Auth가 쿠키 저장소를 비활성화하는 것은 아닙니다.

```powershell
node --test postman/login-post-response.test.cjs postman/refresh-post-response.test.cjs
npx.cmd --yes newman@6.2.1 run postman/new14181.postman_collection.json --env-var baseUrl=https://localhost:8443 --insecure
node examples/browser/server.cjs
```

다른 포트는 `--env-var baseUrl=https://localhost:포트`, 다른 회원은 `--env-var username=user2`를 사용합니다. 브라우저 가상 실습은 `http://127.0.0.1:18181/storage.html` 및 `/cookies.html`입니다. 실제 키를 가상 XSS·서명 예제나 온라인 디코더에 넣지 않습니다.

최종 검증: Java 174개, Node 23개 통과. user1·user2 각각 HTTP 23요청·28검증 통과. JWT 변조·만료·claims·재발급·이름 최신성, BCrypt 저장·비교, 관리자 경계, 필터의 조기 JSON 오류·익명 통과, 컨트롤러 이전 URL 인가, 중복 재발급 제거, 동시 요청의 컨텍스트 격리, 쿠키 속성·삭제, CORS 사전 요청·오류 응답을 포함합니다. HTTP 실습은 HTTPS localhost에서 진행했고, 별도 HTTPS 29검증으로 쿠키·CORS·문서·Boot JSON 설정 공유도 확인했습니다. 실행 보고서·DB·실제 인증 값은 커밋하지 않습니다.

## 원본과 범위

기준은 [원본 132](https://github.com/jhs512/p-14181-2/tree/132)입니다. 기존 엔티티 비교·claims 타입 방어·환경변수 키 분리를 유지하고, 안전한 공백 파싱·실제 공개 경로·인증 값 로그 제거·필터 JSON 인코딩·비밀번호 바이트 경계를 보완했습니다. 단계별 차이와 검증은 각 강의 문서를 참고합니다.

과거 강의 문서는 당시의 중간 구현과 검증 결과를 기록합니다. 113~114·115~117·120~121강은 연관된 설명 또는 최종 차이가 없는 구간을 함께 정리했습니다. 이번에는 123~124강을 묶고 코드 변경이 있는 125~132강은 각각 기록했습니다. 133강 이후 코드는 적용하지 않았습니다.
