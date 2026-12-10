# 046 · 63강: 데이터와 서명으로 위조를 판별

## 이전 상태 → 이번 학습

임의 API Key는 DB에 등록돼 있는지 조회합니다. 서명 JWT는 데이터와 서명을 함께 보내고 서버가 검증 키로 서명을 확인하는 방식을 추가하려는 것입니다. 이번 강의에서는 실제 JWT 라이브러리 도입 전에 원리를 분리해 실습합니다.

## 데이터가 많아도 서명이 없으면 믿을 수 없다

`{"id":1,"username":"user1"}`은 누구나 id를 2로 바꿀 수 있습니다. HMAC 서명은 비밀 키와 데이터로 계산합니다. 데이터가 바뀌면 기존 서명이 맞지 않아 거부됩니다. 키는 서버가 관리하고 클라이언트에게 함께 보내지 않습니다.

[로컬 서명 실습](../../examples/security/signature-demo.cjs)은 원문·변조·다른 키의 결과를 비교합니다. 이것은 설명용 HMAC 예제이며 JWT 규격 구현이나 서비스 인증 모듈이 아닙니다. 실제 JWT는 다음 64강부터 JJWT를 사용합니다.

## 실행과 확인

```powershell
node examples/security/signature-demo.cjs
node --test examples/security/signature-demo.test.cjs
```

원문은 true, 데이터 변조와 다른 키는 false입니다. 잘못된 서명 형식도 예외 없이 거부하는지 테스트합니다. 사용한 키와 데이터는 가상 로컬 실습 값입니다.

## 구분할 점

서명은 암호화가 아닙니다. 서명된 JWT payload는 읽을 수 있으므로 비밀번호·API Key를 넣지 않습니다. 유효한 서명 외에도 만료·필수 claims·발급자 등 애플리케이션에 필요한 검증이 있어야 합니다. 실제 요청에 JWT를 쓰는 변경은 아직 하지 않습니다.

출처: [강의 63강](https://www.slog.gg/p/14181), [JJWT의 JWS 설명](https://github.com/jwtk/jjwt). 원본 서버 커밋이 없는 개념 강의에 별도 가상 실습을 추가했습니다.
