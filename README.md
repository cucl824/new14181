# new14181

Spring Boot 회원 인증·작성자 인가·요청 스코프 공통화 과정을 **18~34강**까지 단계별로 학습합니다.

[강의 목차](https://www.slog.gg/p/14181) · [원본 저장소](https://github.com/jhs512/p-14181-2) · [시작 코드: 원본 태그 015](https://github.com/jhs512/p-14181-2/tree/015)

원본 `015`(`3ffaf596c1924044f5b94f58c9bce7e9e608ade0`) 이력을 유지하고 그 뒤에 학습 커밋 `001`~`017`을 쌓았습니다. 커밋 제목의 학습 번호와 원본 강의 태그 번호는 별개입니다. 서버 변경은 해당 강의 원본을 참고하고, 설명·실패 경로 테스트·Postman 실습 파일을 함께 기록합니다.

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

26강은 Postman 설정, 34강은 개념 정리 강의이므로 각각 설정과 문서 변경으로 기록했습니다. 최신 파일은 34강 완료 상태입니다. 과거 단계와 같은 코드를 실습하려면 해당 학습 커밋의 `Browse files`에서 파일을 확인합니다.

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

회원가입 때 UUID API Key를 생성해 DB에 저장하고 로그인 성공 시 기존 키를 반환합니다. Postman은 성공 응답의 키를 컬렉션 변수에 저장합니다. 이후 인증을 상속한 요청에 Bearer 헤더를 붙입니다.

```mermaid
sequenceDiagram
    participant P as Postman
    participant C as Controller
    participant R as 요청별 Rq
    participant S as Service / DB
    P->>C: 로그인 (username, password)
    C->>S: 회원 조회 및 비밀번호 확인
    C-->>P: 저장된 API Key 반환
    Note over P: Post-response로 컬렉션 변수 저장
    P->>C: 글/댓글 변경 + Bearer 헤더
    C->>R: getActor()
    R->>S: API Key로 회원 조회
    R-->>C: 인증된 회원
    C->>C: 해당 글/댓글 작성자인지 인가
    C->>S: 허용 시 저장/수정/삭제
    C-->>P: 처리 결과
```

| 구분 | 담당 | 하는 일 |
|---|---|---|
| 인증 | Rq.getActor | 현재 요청 헤더로 회원 확인 |
| 인가 | 글·댓글 컨트롤러 | 수정/삭제할 자원의 작성자와 비교 |
| 업무 처리 | 서비스·엔티티 | 중복 가입 방지와 실제 데이터 처리 |
| 요청 수명 | Spring RequestScope | 같은 요청의 실제 Rq 재사용, 요청 간 분리 |

Rq는 로그인 세션·토큰 저장소·Spring Security 필터가 아닙니다. 컨트롤러가 getActor를 호출하는 쓰기 경로에서 인증합니다. 같은 Rq라도 회원 조회 결과를 자동으로 캐시하지 않습니다. JWT, 비밀번호 해시, 토큰 만료·로그아웃 무효화는 이 학습 범위에 포함하지 않습니다.

## 현재 API와 오류

| API | 접근 기준 |
|---|---|
| POST /api/v1/members | 공개 회원가입 |
| POST /api/v1/members/login | 아이디·비밀번호 확인 |
| GET /api/v1/posts, GET /api/v1/posts/{id} | 공개 조회 |
| POST /api/v1/posts | 인증 회원 |
| PUT /api/v1/posts/{id}, DELETE /api/v1/posts/{id} | 해당 글 작성자 |
| GET /api/v1/posts/{postId}/comments[/{id}] | 댓글 목록/상세 공개 조회 |
| POST /api/v1/posts/{postId}/comments | 인증 회원 |
| PUT/DELETE /api/v1/posts/{postId}/comments/{id} | 해당 댓글 작성자 |

`[/{id}]`는 목록과 상세 두 경로를 줄여 표시한 것이며, 대괄호를 URL에 입력하지 않습니다.

| Rq 인증 결과 | HTTP / resultCode |
|---|---|
| 헤더 누락·공백 | 401 / 401-1 |
| Bearer 형식 오류 | 401 / 401-2 |
| 유효하지 않은 API Key | 401 / 401-3 |
| 인증은 됐지만 작성자가 아님 | 403 / 403-1 |
| 본문 형식/필드 검증 오류 | 400 / 400-1 |

25강의 필수 헤더 누락은 MVC가 먼저 처리해 400이었지만, 33강 이후 쓰기 인증은 Rq에서 해석하므로 누락 시 401입니다. 로그인 API의 아이디/비밀번호 오류 코드는 별도이며 20강 문서를 참고합니다.

## Postman 실습과 검증

`postman/new14181.postman_collection.json`을 Import합니다. baseUrl은 서버 주소로 설정합니다. 컬렉션 인증은 Bearer {{apiKey}}, 폴더와 쓰기 요청은 부모 인증을 상속합니다. 공개 요청은 No Auth로 제외합니다.

로그인 → 글 생성/수정 → 댓글 생성/조회/수정/삭제 → 글 삭제 순서입니다. postId/commentId는 응답에서 저장하므로 기존 글이나 댓글을 임의로 지우지 않습니다. 실제 API Key와 실행 보고서는 공유 파일에 저장하지 않습니다.

```powershell
node --test postman/login-post-response.test.cjs
npx.cmd --yes newman@6.2.1 run postman/new14181.postman_collection.json
```

Newman은 기본 포트 8080에서 서버가 실행 중일 때 사용합니다. 다른 포트면 `--env-var baseUrl=http://localhost:변경한포트`를 추가합니다. 다른 회원은 `--env-var username=user2`로 확인할 수 있습니다.

검증: 서버 테스트 45개, Post-response 테스트 6개 통과. 회원 두 명 각각 실제 HTTP 요청 10개와 상태 코드 검증 10개를 통과했고 작성자도 확인했습니다. 타인 변경 거부 뒤 원문 보존, 부모 글 경로 우회 방지, 엔티티 프록시 비교, 요청 스코프 분리를 포함합니다.

## 원본 대비 보완

원본 서버 기준은 033입니다. 27강의 BaseEntity 비교에서 실제 타입과 저장된 ID를 유지하도록 보완했고, 28강 삭제 경로의 ‘수정 권한’ 메시지를 ‘삭제 권한’으로 정정했습니다. 그 외 단계별 설명과 검증 테스트, Postman 파일을 추가했습니다. 각 강의 문서에서 원본 참고 링크와 차이를 확인할 수 있습니다.
