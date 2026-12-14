# 074 · 91강: 내 정보 응답 간소화와 username 추가

## 이전 상태 → 이번 변경

내 정보가 RsData.data 안에 있던 형식을 MemberWithUsernameDto 직접 응답으로 바꿉니다. id·날짜·username·name을 반환하며 password·API Key는 제외합니다.

## 동작과 영향

인증 id → DB 최신 회원 조회 → DTO 직접 반환입니다. 이제 클라이언트는 data.id 대신 id를 읽습니다. 로그인·글·댓글의 기존 RsData 응답은 그대로라 모든 응답을 일괄 변경하지 않습니다.

## 확인

원본 내 정보 테스트와 기존 개인정보·쿠키·JWT·최신성 테스트의 경로를 새 계약에 맞췄습니다. Postman의 미노출 확인도 직접 DTO를 검사합니다. 오류 응답의 resultCode·msg 계약은 유지합니다.

출처: [원본 091~091-2](https://github.com/jhs512/p-14181-2/tree/091-2).
