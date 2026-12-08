# 001 · 18강: 회원가입 API

## 이전에는

`MemberService.join()`과 `Member` 엔티티는 있었지만 외부에서 JSON을 보내 가입할 HTTP API가 없었습니다. 초기 데이터 생성 코드만 서비스를 호출했습니다.

## 이번에 달라진 점

- `ApiV1MemberController`에 `POST /api/v1/members`를 추가합니다.
- 요청 DTO `MemberJoinReqBody`로 username, password, nickname을 받습니다.
- `@Valid`, `@NotBlank`, `@Size`로 빈 값과 길이를 검사합니다.
- 같은 아이디가 있으면 `409-1` 오류를 냅니다. 이 시점에는 컨트롤러가 검사합니다.
- 응답은 `MemberDto`에 필요한 필드만 담습니다. 비밀번호와 API Key는 회원가입 응답에 포함하지 않습니다.

## 요청이 지나가는 순서

JSON → 요청 DTO 검증 → 컨트롤러의 중복 아이디 검사 → MemberService.join → MemberRepository.save → MemberDto → 201 응답

`@Transactional`은 이 작업의 트랜잭션 경계를 만듭니다. 응답 본문의 resultCode가 `201-1`이면 기존 `ResponseAspect`가 실제 HTTP 상태도 201로 설정합니다. 문자열을 반환하는 것만으로 상태 코드가 바뀌는 것은 아닙니다.

## 핵심 구분

요청 DTO는 고객에게 받을 데이터이고, 엔티티는 DB에 저장할 데이터이며, 응답 DTO는 공개할 데이터입니다. 엔티티를 그대로 반환하면 password나 apiKey까지 노출할 수 있으므로 `MemberDto`로 구분합니다.

## 직접 확인

```http
POST /api/v1/members
Content-Type: application/json

{"username":"study18","password":"1234","nickname":"학습회원"}
```

처음에는 201과 회원 정보가 반환됩니다. 같은 username으로 다시 요청하면 409입니다. 회원을 만들 때 API Key도 생성되지만, 이번 회원가입 응답에서 그 값을 알려주지는 않습니다.

## 테스트 읽기

`ApiV1MemberControllerTest.t1`은 JSON 요청을 보내고 HTTP 상태·응답 코드·회원 DTO가 저장된 회원과 일치하는지 검사합니다. 테스트의 `@Transactional` 덕분에 테스트 데이터는 끝난 뒤 롤백됩니다.

참고: [원본 018-2](https://github.com/jhs512/p-14181-2/commit/018-2). 18강의 테스트 추가와 구현을 하나의 학습 커밋으로 묶었습니다.
