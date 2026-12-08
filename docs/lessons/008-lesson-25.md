# 008 · 25강: 필수 헤더 누락도 공통 오류 응답으로 처리

## 이전에는

글 작성에 Authorization 헤더가 필요하지만, 헤더 자체가 없으면 Spring의 `MissingRequestHeaderException` 기본 처리에 맡겼습니다. 우리가 만든 `RsData` 오류 형식과 일관되게 안내하지 못했습니다.

## 이번 변경

`GlobalExceptionHandler`에 해당 예외를 받는 핸들러를 추가했습니다. HTTP 상태는 기존과 같이 400이며 응답 본문을 resultCode/msg/data 형식으로 통일합니다.

```json
{"resultCode":"400-1","msg":"Authorization-NotBlank-필수 헤더 누락에 대한 설명","data":null}
```

메시지의 마지막 부분은 Spring의 예외 설명입니다. 이 예시는 형식을 보여 주기 위한 것입니다.

## 동작 흐름

요청 → 필수 @RequestHeader 해석 → 헤더가 없으면 컨트롤러 실행 전에 예외 → 전역 예외 처리기 → 공통 JSON과 400 응답

빈 값을 보낸 것과 헤더 자체를 보내지 않은 것은 다른 상황입니다. 이 강의는 ‘헤더가 아예 없는 경우’의 예외 처리입니다. DB에 없는 API Key가 들어오는 경우는 기존처럼 인증 실패 401입니다.

## 이전과 달라지지 않는 것

인증 정보를 쿠키나 세션으로 옮긴 것이 아닙니다. Bearer API Key 전달과 회원 조회는 그대로입니다. 33강에서는 인증 해석 책임이 Rq로 옮겨지므로 누락 응답도 그 시점에 401로 바뀝니다.

## 확인

`PostAuthorizationHeaderTest`에서 헤더 없이 쿼리 키만 보내도 글을 작성할 수 없고, 오류 본문이 400-1과 Authorization 필드 안내를 포함하는지 검사합니다.

참고: [원본 025](https://github.com/jhs512/p-14181-2/commit/025).
