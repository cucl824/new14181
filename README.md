# new14181

Spring Boot 회원 인증·작성자 인가·요청 스코프 공통화 과정을 **18~52강**까지 단계별로 학습합니다.

[강의 목차](https://www.slog.gg/p/14181) · [원본 저장소](https://github.com/jhs512/p-14181-2) · [시작 코드: 원본 태그 015](https://github.com/jhs512/p-14181-2/tree/015)

원본 `015`(`3ffaf596c1924044f5b94f58c9bce7e9e608ade0`) 이력을 유지하고 그 뒤에 학습 커밋 `001`~`035`을 쌓았습니다. 커밋 제목의 학습 번호와 원본 강의 태그 번호는 별개입니다. 서버 변경은 해당 강의 원본을 참고하고, 설명·실패 경로 테스트·Postman 실습 파일을 함께 기록합니다.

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

코드 변경이 없는 개념 강의는 설명·브라우저 실습·요청 예제로 기록했습니다. 최신 파일은 52강 완료 상태입니다. 과거 문서는 당시 구현을 설명하므로 해당 학습 커밋의 파일과 함께 읽습니다.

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

회원가입 때 UUID API Key를 생성해 DB에 저장합니다. 로그인 성공 시 기존 키를 JSON과 apiKey 쿠키로 반환합니다. JWT나 서버 세션 로그인 방식은 아닙니다.

```mermaid
sequenceDiagram
    participant P as 클라이언트
    participant C as Controller
    participant R as 싱글턴 Rq
    participant S as Service / DB
    P->>C: 로그인 (username, password)
    C->>S: 회원 조회·비밀번호 확인
    C-->>P: JSON apiKey + Set-Cookie (Path=/, HttpOnly)
    P->>C: Bearer 헤더 또는 apiKey 쿠키
    C->>R: getActor()
    Note over R: 비어 있지 않은 Authorization 우선
    R->>S: 선택한 API Key로 회원 조회
    R-->>C: 인증한 회원
    C->>C: 엔티티의 작성자 권한 검사 호출
    C->>S: 허용 시 저장·수정·삭제
    C-->>P: 처리 결과
```

| 책임 | 담당 | 내용 |
|---|---|---|
| HTTP 입력 | Rq.getHeader / getCookieValue | null·공백을 기본값으로 처리 |
| 인증 | Rq.getActor | 헤더 우선, 없거나 공백이면 쿠키 키로 DB 회원 확인 |
| 인가 | Post / PostComment | 작성자만 수정·삭제 허용 |
| 업무 처리 | 서비스·엔티티 | 중복 가입 방지와 데이터 처리 |
| HTTP 응답 | Rq.setCookie | 쿠키 작성, Path=/·HttpOnly |
| 요청 분리 | Spring의 현재 요청·응답 접근 객체 | Rq는 싱글턴이며 사용자별 상태를 필드에 보관하지 않음 |

잘못된 Authorization이 있으면 유효한 쿠키가 있어도 인증에 실패합니다. 헤더와 쿠키가 서로 다른 회원이면 헤더 회원을 선택합니다. 쿠키는 브라우저에 저장되지만 회원의 API Key는 DB에서 확인합니다. 쿠키의 세션 수명과 API Key 자체의 만료는 다른 개념입니다.

Rq는 Spring Security 필터나 토큰 저장소가 아닙니다. 컨트롤러가 getActor를 호출하는 경로에서 인증합니다. 회원 조회 결과를 자동으로 캐시하지 않습니다. HttpOnly여도 현재 로그인 JSON에는 키가 포함됩니다. 비밀번호 해시·JWT·키 만료·로그아웃 무효화·운영용 CSRF/Cookie 정책은 이 학습 범위에서 구현하지 않았습니다.

## 현재 API와 오류

| API | 접근 기준 |
|---|---|
| POST /api/v1/members | 공개 회원가입 |
| POST /api/v1/members/login | 아이디·비밀번호 확인, JSON·쿠키 반환 |
| GET /api/v1/members/me | 인증한 자신의 공개 정보, password·apiKey 제외 |
| GET /api/v1/posts, GET /api/v1/posts/{id} | 공개 조회 |
| POST /api/v1/posts | 인증 회원 |
| PUT /api/v1/posts/{id}, DELETE /api/v1/posts/{id} | 해당 글 작성자 |
| GET /api/v1/posts/{postId}/comments[/{id}] | 댓글 목록/상세 공개 조회 |
| POST /api/v1/posts/{postId}/comments | 인증 회원 |
| PUT/DELETE /api/v1/posts/{postId}/comments/{id} | 해당 댓글 작성자 |

`[/{id}]`는 목록과 상세 두 경로의 축약 표기입니다.

| 결과 | HTTP / resultCode |
|---|---|
| 선택한 인증 키 없음 | 401 / 401-1 |
| Authorization의 Bearer 형식 오류 | 401 / 401-2 |
| DB에 없는 API Key | 401 / 401-3 |
| 작성자가 아닌 회원의 수정 / 삭제 | 403 / 403-1 또는 403-2 |
| 본문 형식·필드 검증 오류 | 400 / 400-1 |

25강의 필수 헤더 누락은 MVC가 400으로 처리했지만, 33강 이후에는 Rq가 인증 누락을 401로 처리합니다. 로그인 실패 코드는 별도이며 20강 문서를 참고합니다.

## 실습과 검증

Postman에서 `postman/new14181.postman_collection.json`을 Import합니다. 로그인 키는 컬렉션 변수에 자동 저장되고, 쿠키는 Postman 쿠키 저장소에 보관됩니다. 공개·쿠키 단독 요청의 No Auth는 Authorization을 생략하는 설정이며 쿠키 저장소를 비활성화하지 않습니다.

회원가입 → 로그인 → 쿠키·헤더 내 정보 조회 → 글 생성/수정 → 댓글 생성/조회/수정/삭제 → 글 삭제 순서입니다. 이번 실행에서 생성한 글·댓글 ID를 사용합니다. 실제 키와 실행 보고서는 커밋하지 않습니다.

```powershell
node --test postman/login-post-response.test.cjs
npx.cmd --yes newman@6.2.1 run postman/new14181.postman_collection.json
node examples/browser/server.cjs
```

브라우저 실습은 `http://127.0.0.1:18181/storage.html` 및 `/cookies.html`에서 사용합니다. 가상 값으로 저장소·쿠키·HttpOnly를 비교하며 실제 회원 키를 넣지 않습니다. XSS 예제는 `examples/security`, 두 인증 전달 방식의 HTTP 예제는 `examples/http`에 있습니다.

Newman 기본 서버는 8080입니다. 다른 포트는 `--env-var baseUrl=http://localhost:변경한포트`, 다른 회원은 `--env-var username=user2`를 사용합니다. 최종 검증: Java 테스트 73개, Node 테스트 16개, 두 회원 각각 실제 HTTP 12요청·13검증 통과. 쿠키·헤더 우선순위, 실패 후 원문 보존, 요청 간 분리와 빈 쿠키 경계를 포함합니다.

## 원본과 학습 기록

최신 서버 기준은 [원본 052-3](https://github.com/jhs512/p-14181-2/tree/052-3)입니다. BaseEntity의 실제 엔티티 타입과 저장된 ID 비교 보완을 유지했습니다. 설명 문서·브라우저 예제·실패 경로 테스트·Postman 실습 파일을 추가했으며 원본 참고 링크와 각 단계의 차이는 강의별 문서에 기록했습니다. 53강 이후 코드는 적용하지 않았습니다.
