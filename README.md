# new14181

Spring Boot 회원가입·로그인과 API Key 전달 방식을 18강부터 24강까지 단계별로 학습합니다.

[강의 목차](https://www.slog.gg/p/14181) · [원본 프로젝트](https://github.com/jhs512/p-14181-2) · [시작 코드: 015](https://github.com/jhs512/p-14181-2/tree/015)

원본 `015`(`3ffaf596c1924044f5b94f58c9bce7e9e608ade0`) 이력 위에 학습 커밋 `001`~`007`을 쌓습니다. 서버 변경은 원본 강의 커밋을 참고하며, 강의별 설명과 Postman 실습 파일을 함께 기록합니다.

| 학습 커밋 | 강의 | 전 단계에서 달라지는 점 | 설명 |
|---|---|---|---|
| 001 | 18강 | HTTP 요청으로 회원가입하고 회원 DTO 반환 | [회원가입](docs/lessons/001-lesson-18.md) |
| 002 | 19강 | 아이디 중복 검사를 컨트롤러에서 서비스로 이동 | [중복 검사 책임](docs/lessons/002-lesson-19.md) |
| 003 | 20강 | 아이디·비밀번호 확인 후 회원 정보와 API Key 반환 | [로그인](docs/lessons/003-lesson-20.md) |
| 004 | 21강 | Postman 컬렉션 변수로 API Key를 한 곳에서 관리 | [컬렉션 변수](docs/lessons/004-lesson-21.md) |
| 005 | 22강 | 로그인 성공 응답의 API Key를 변수에 자동 저장 | [자동 갱신](docs/lessons/005-lesson-22.md) |
| 006 | 23강 | API Key 전달 위치를 쿼리에서 Authorization 헤더로 변경 | [헤더 인증](docs/lessons/006-lesson-23.md) |
| 007 | 24강 | Postman의 Bearer Token 인증 설정으로 헤더 생성 | [Bearer 설정](docs/lessons/007-lesson-24.md) |

## 실행

JDK 25가 필요합니다. Gradle은 저장소의 Wrapper를 사용합니다.

```powershell
.\gradlew.bat test
.\gradlew.bat bootRun
```

기본 주소는 `http://localhost:8080`, Swagger UI는 `http://localhost:8080/swagger-ui/index.html`입니다. 다른 서버가 실행 중이면 다음처럼 포트를 바꿉니다.

```powershell
.\gradlew.bat bootRun --args="--server.port=8082"
```

개발 프로필은 프로젝트 폴더의 H2 파일 `db_dev.mv.db`, 테스트 프로필은 메모리 H2를 사용합니다. 초기 실습 회원은 `user1` / `1234`입니다.

## 읽는 순서

각 문서의 **이전 → 이번 변경 → 요청 흐름 → 직접 확인** 순서로 읽습니다. 커밋 본문에도 변경 이유와 검증 결과를 남깁니다.

```powershell
git log --oneline
git show <확인할-커밋>
git diff <이전-커밋> <이번-커밋>
```

해당 시점의 전체 코드는 GitHub 커밋 화면에서 `Browse files`로 볼 수 있습니다. 진행 중인 로컬 변경이 있을 때 과거 커밋으로 이동하면 안 됩니다.

## 이 단계의 인증 모델

회원가입할 때 `Member`가 UUID API Key를 생성하고 DB에 저장합니다. 로그인은 기존 API Key를 반환합니다. JWT, 토큰 만료, 비밀번호 해시, Spring Security 도입은 이번 18~24강 범위에 포함하지 않습니다. 실습용 비밀번호와 API Key를 실제 서비스의 자격 증명으로 사용하지 않습니다.

## Postman 실습

`postman/new14181.postman_collection.json`을 Import합니다. baseUrl은 기본적으로 `http://localhost:8080`이며, 포트를 바꾸면 해당 변수도 함께 바꿉니다. 단계별로 달라지는 설정은 21~24강 설명 문서를 따릅니다. 실제 로그인 API Key는 저장소에 올리지 않습니다.
