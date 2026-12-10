# 041 · 58강: 글 작성의 인증 흐름을 끝까지 따라가기

## 이전 상태 → 이번 정리

Bearer 헤더·쿠키·Swagger 설정을 각각 구현했습니다. 이번 강의는 코드를 더 추가하지 않고 글 작성 요청에서 이들이 어떻게 연결되는지 설명합니다.

```mermaid
sequenceDiagram
    participant B as 브라우저 / Postman
    participant C as 글 컨트롤러
    participant R as Rq
    participant M as MemberService / DB
    participant P as PostService / DB
    B->>C: POST /posts + 본문 + 인증 정보
    C->>R: getActor()
    R->>R: 헤더 우선, 없으면 쿠키
    R->>M: API Key로 회원 조회
    M-->>R: 회원 또는 없음
    R-->>C: 인증된 actor 또는 401
    C->>P: write(actor, title, content)
    P-->>C: 저장한 글
    C-->>B: 201 + 글 DTO
```

## 중요한 경계

요청 본문의 authorId로 작성자를 정하지 않습니다. 서버가 인증한 actor를 서비스에 넘깁니다. 글 수정·삭제는 getActor 다음에 엔티티의 작성자 검사도 수행합니다. 로그인 성공과 타인 글을 변경할 권한은 다릅니다.

| 경우 | 처리 |
|---|---|
| 키 없음 | 401-1, 글 저장 전 중단 |
| Bearer 형식 오류 | 401-2 |
| DB에 없는 키 | 401-3 |
| user2의 유효한 키로 작성 | user2 작성자의 글 생성 |
| user2가 user1 글 수정 | 403-1, 원문 보존 |

## 직접 확인한 결과

실제 로컬 서버에서 인증 없는 글 작성은 401, Bearer user2 요청은 201-1·작성자 유저2를 확인했습니다. 이번 실습에서 만든 글만 같은 작성자 키로 삭제해 정리했습니다. 기존 무인증 미저장·타인 인가 거부 테스트도 유지합니다.

작성 순서를 이해하려면 ApiV1PostController.write → Rq.getActor → MemberService.findByApiKey → PostService.write를 따라 읽습니다. 이 단계에는 JWT 처리가 아직 없습니다.

출처: [강의 58강](https://www.slog.gg/p/14181). 서버 변경이 없는 흐름 설명 강의입니다.
