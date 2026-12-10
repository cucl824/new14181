# new14181

Spring Boot 회원가입·API Key/쿠키/JWT 인증·작성자 인가를 **18~75강**까지 단계별로 학습합니다.

[강의 목차](https://www.slog.gg/p/14181) · [원본 저장소](https://github.com/jhs512/p-14181-2) · [시작 코드: 원본 태그 015](https://github.com/jhs512/p-14181-2/tree/015)

원본 `015`(`3ffaf596c1924044f5b94f58c9bce7e9e608ade0`) 이력을 유지하고 그 뒤에 학습 커밋 `001`~`058`을 쌓았습니다. 커밋 제목의 학습 번호와 원본 강의 태그 번호는 별개입니다. 서버 변경은 해당 강의 원본을 참고하고, 설명·실패 경로 테스트·Postman 실습 파일을 함께 기록합니다.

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

코드 변경이 없는 개념 강의는 설명·브라우저 실습·요청 예제로 기록했습니다. 최신 파일은 75강 완료 상태입니다. 과거 문서는 당시 구현을 설명하므로 해당 학습 커밋의 파일과 함께 읽습니다.

```powershell
git log --oneline
git show <확인할-커밋>
git diff <이전-커밋> <이번-커밋>
```

## 실행

JDK 25와 저장소에 포함된 Gradle Wrapper를 사용합니다.

```powershell
.\gradlew.bat test
.\gradlew.bat bootRun
```

기본 주소는 `http://localhost:8080`, Swagger UI는 `http://localhost:8080/swagger-ui/index.html`입니다. 포트가 사용 중이면 다음처럼 변경합니다.

```powershell
.\gradlew.bat bootRun --args="--server.port=8082"
```

개발 프로필은 프로젝트 폴더의 H2 파일 `db_dev.mv.db`, 테스트 프로필은 메모리 H2를 사용합니다. 초기 실습 회원은 `user1`, `user2`, `user3`이고 비밀번호는 `1234`입니다. 이 값들은 강의의 로컬 실습용 데이터입니다.

## 최신 인증·인가 흐름

회원가입 때 UUID API Key를 DB에 저장합니다. 로그인 성공 시 기존 API Key와 서명 JWT accessToken을 JSON 및 HttpOnly 쿠키로 반환합니다. 토큰 서명 키는 클라이언트에 보내지 않습니다.

```mermaid
sequenceDiagram
    participant C as 클라이언트
    participant A as 회원 API
    participant M as MemberService
    participant T as AuthTokenService / Ut.jwt
    participant R as Rq
    participant D as DB
    C->>A: 아이디·비밀번호 로그인
    A->>M: 회원 조회·확인
    M->>T: id·username으로 JWT 생성
    T-->>A: accessToken
    A-->>C: apiKey + accessToken (JSON·쿠키)
    C->>R: 인증 API 요청 + 헤더 또는 쿠키
    R->>T: accessToken 있으면 서명·만료·claims 검증
    R->>D: 유효 JWT의 id로 회원 조회
    Note over R,D: JWT 사용 불가 시 API Key로 조회
    R-->>C: 인증 회원 기준으로 API 실행·작성자 인가
```

| 책임 | 담당 |
|---|---|
| HTTP 헤더·쿠키 읽기, 인증 순서 | Rq |
| 외부에 제공하는 회원·토큰 기능 | MemberService |
| 회원 토큰 생성·claims 해석 | AuthTokenService (메서드는 같은 패키지에서 사용) |
| JJWT 생성·서명/만료 검증·claims 추출 | Ut.jwt |
| 글·댓글 수정/삭제 권한 | Post / PostComment |
| 쿠키 발급·삭제 | Rq.setCookie / deleteCookie |

Rq는 싱글턴이지만 사용자 상태를 필드에 보관하지 않습니다. Spring의 현재 요청·응답 접근 객체로 각 요청을 읽습니다. Spring Security 필터나 서버 세션 저장소를 도입한 구조는 아닙니다.

## 인증 정보 전달 규칙

| 방법 | 형식 |
|---|---|
| API Key만 헤더로 | Authorization: Bearer apiKey |
| JWT도 헤더로 | Authorization: Bearer apiKey accessToken |
| 쿠키 | apiKey와 선택적인 accessToken |

75강의 헤더는 강의 전용 복합 형식입니다. 일반적인 OAuth의 JWT 단독 Bearer 형식과 다릅니다. Postman 컬렉션은 Bearer 값으로 `{{apiKey}} {{accessToken}}`을 사용합니다. Swagger Authorize에도 같은 순서로 값을 넣습니다.

비어 있지 않은 Authorization이 있으면 쿠키보다 우선합니다. 잘못된 헤더를 유효한 쿠키로 우회하지 않습니다. 인증 API에서 apiKey 값은 필수이고 accessToken은 선택입니다. 유효한 JWT가 있으면 JWT 회원을 우선하며, 이때 apiKey는 값의 존재만 확인하고 DB 키 검증은 생략합니다. JWT가 없거나 무효·만료됐거나 해당 회원을 찾지 못하면 API Key 조회로 넘어갑니다.

**75강에도 유효 JWT의 회원을 findById로 조회하는 임시 코드가 남습니다.** DB 조회 없는 인증이나 자동 토큰 재발급을 구현한 단계가 아닙니다. JWT가 만료돼도 API Key가 유효하면 fallback 인증이 가능하며 accessToken을 자동 재발급하지는 않습니다.

## 설정과 쿠키

| 항목 | 현재 상태 |
|---|---|
| JWT_SECRET_KEY | 운영 환경변수. 공통 YAML에 실제 키를 저장하지 않음 |
| ACCESS_TOKEN_TTL_SECONDS | 기본 1200초(20분), 발급 시 고정 만료 |
| dev/test 키 | 환경변수가 없으면 공개된 학습용 기본값 |
| 샘플 API Key | 비운영 초기 샘플 5명만 username과 같음 |
| 일반 회원 API Key | UUID |
| 두 인증 쿠키 | Path=/, HttpOnly, 세션 쿠키 |
| 로그아웃 | 두 쿠키를 Max-Age=0으로 삭제. DB 키·기존 JWT 자체는 폐기하지 않음 |

HttpOnly여도 로그인 JSON에는 두 인증 값이 포함됩니다. JWT payload에는 id·username·iat·exp만 담고 비밀번호·API Key는 넣지 않습니다. 세션 쿠키와 JWT 만료 시각은 다른 개념입니다. 활동할 때마다 JWT 유효 시간이 연장되지 않습니다.

## API와 오류

| API | 접근 기준 |
|---|---|
| POST /api/v1/members | 공개 회원가입 |
| POST /api/v1/members/login | 아이디·비밀번호 확인, 두 인증 값 발급 |
| DELETE /api/v1/members/logout | 쿠키 삭제 응답 |
| GET /api/v1/members/me | 인증 회원 자신의 정보, password·apiKey 제외 |
| GET /api/v1/posts[/{id}] | 공개 조회 |
| POST /api/v1/posts | 인증 회원 |
| PUT/DELETE /api/v1/posts/{id} | 해당 글 작성자 |
| GET /api/v1/posts/{postId}/comments[/{id}] | 공개 댓글 조회 |
| POST /api/v1/posts/{postId}/comments | 인증 회원 |
| PUT/DELETE /api/v1/posts/{postId}/comments/{id} | 해당 댓글 작성자 |

`[/{id}]`는 목록·상세 두 경로의 축약 표기입니다. 키 없음은 401-1, Bearer 형식 오류는 401-2, 최종 API Key 조회 실패는 401-3입니다. 타인 글·댓글 수정/삭제는 403-1/403-2이며 입력 검증은 400-1입니다. 로그인 오류 코드는 별도입니다.

## 실습과 검증

Postman에서 `postman/new14181.postman_collection.json`을 Import합니다. 로그인 성공 후 두 값을 함께 갱신하고 로그아웃 성공 후 둘 다 비웁니다. 공유 변수의 초기값은 비워 둡니다. No Auth는 Authorization을 생략하는 설정이며 쿠키 저장소를 끄는 설정은 아닙니다.

회원가입 → 로그인 → 쿠키·헤더 내 정보 → 이번 실행의 글·댓글 생성/수정/삭제 → 로그아웃 → 쿠키 인증 401을 확인합니다. 회원을 바꾸려면 `--env-var username=user2`를 사용합니다.

```powershell
node --test postman/login-post-response.test.cjs
npx.cmd --yes newman@6.2.1 run postman/new14181.postman_collection.json
node examples/browser/server.cjs
```

다른 서버 포트는 `--env-var baseUrl=http://localhost:변경한포트`를 추가합니다. 브라우저 저장소·쿠키 실습은 `http://127.0.0.1:18181/storage.html`과 `/cookies.html`입니다. `examples/security`는 가상 XSS·서명 원리 예제이며 실제 키를 넣지 않습니다. `examples/http`에는 단계별 요청 예제가 있습니다.

최종 검증: Java 테스트 116개, Node 테스트 20개, user1·user2 각각 실제 HTTP 14요청·15검증 통과. JWT 변조·만료·claims 타입, 헤더/쿠키 우선순위, API Key fallback, 인가 거부 후 원문 보존을 포함합니다. 실행 보고서·로컬 DB·실제 인증 값은 커밋하지 않습니다.

## 원본과 학습 범위

최신 기준은 [원본 075](https://github.com/jhs512/p-14181-2/tree/075)입니다. BaseEntity의 실제 타입·저장된 ID 비교, 운영 샘플 키 조건·isTest 수정, UTF-8 키 처리, claims·빈 Bearer 입력 방어, 환경변수 키 분리를 보완했습니다. 강의별 문서에 차이와 검증 결과를 기록했습니다.

이 저장소는 단계별 학습용입니다. 비밀번호 해시, 운영용 CSRF·쿠키 정책, 토큰 폐기·회전·자동 재발급은 이 범위에서 완성하지 않았습니다. 76강 이후 코드는 적용하지 않았습니다.
