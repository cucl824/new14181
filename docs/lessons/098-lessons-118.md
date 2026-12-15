# 098 · 118강: 관리자 역할을 Security에 전달

## 이전 → 변경

인증 객체의 권한 목록이 비어 있던 상태에서 Member.isAdmin()이 참인 회원에게 ROLE_ADMIN을 부여합니다. 일반 회원은 여전히 인증된 요청이지만 관리자 역할은 없습니다.

## 흐름과 이유

키·JWT로 회원 확인 → isAdmin 정책 평가 → SimpleGrantedAuthority("ROLE_ADMIN") → SecurityUser → Authentication. 다음 강의의 hasRole("ADMIN")이 이 목록을 사용합니다. hasRole은 기본 접두사 ROLE_를 붙이므로 설정에는 ADMIN, 실제 권한 문자열에는 ROLE_ADMIN을 사용합니다.

현재 관리자 정책은 username이 admin/system인지 보는 강의용 규칙입니다. 관리자 계정 테이블이나 변경 가능한 권한 DB를 새로 만든 것은 아닙니다. 유효 JWT의 신원 정보는 발급 당시 값이므로 그 요청마다 DB의 최신 권한을 재조회하는 설계도 아닙니다.

## 보존한 방어

118강의 UTF-8 응답과 빈 Bearer 처리 보완을 반영했습니다. 이전의 JSON 직렬화·이미 전송된 응답 보호·공백 파싱·민감 정보 로그 제거는 유지했습니다. 비어 있는 Bearer가 인증 성공을 뜻하지 않으며, 뒤의 보호 API는 계속 거부됩니다.

## 확인

admin·system은 ROLE_ADMIN을 받고 user1은 받지 않는 세 사례를 테스트합니다. 아직 관리자 URL의 입구 권한 검사는 다음 119강이므로 기존 컨트롤러 검사를 유지합니다.

출처: [118강](https://www.slog.gg/p/14181), [원본 118](https://github.com/jhs512/p-14181-2/tree/118).