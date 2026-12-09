# 025 · 42강: XSS와 안전한 텍스트 출력

## 이번에 배우는 것

사용자가 쓴 문자열을 브라우저가 코드나 HTML로 해석하면 XSS가 발생할 수 있습니다. 일반 텍스트로 보여 줄지, 허용한 HTML로 보여 줄지를 구분해야 합니다. 서버 API를 바꾸는 강의는 아닙니다.

React의 일반 문자열 JSX 출력과 Thymeleaf의 th:text는 텍스트를 escape합니다. dangerouslySetInnerHTML, th:utext처럼 HTML을 직접 삽입하는 경로는 같은 보호를 기대하면 안 됩니다. 프레임워크가 있다고 모든 URL·DOM 조작까지 자동으로 안전해지는 것은 아닙니다.

## 로컬 실습

```powershell
node --test examples/security/escape.test.cjs
```

escape.cjs는 일반 HTML 텍스트 위치의 특수문자를 변환해 보는 예제입니다. 태그처럼 보이는 입력도 실행하지 않고 문자열로 검증합니다. 이 작은 함수가 URL·JavaScript·CSS 등 모든 문맥을 방어하는 범용 보안 도구인 것은 아닙니다.

## 꾸민 본문은 어떻게 하나요?

사용자에게 굵은 글씨·이미지 등을 허용하려면 ‘방어를 꺼도 된다’고 이해하면 안 됩니다. 허용할 구조를 정하고 검증된 HTML sanitizer를 사용하는 별도 설계가 필요합니다. 텍스트만 필요하면 textContent 같은 텍스트 출력 경로를 선택합니다. [OWASP의 출력·HTML 정제 안내](https://cheatsheetseries.owasp.org/cheatsheets/Cross_Site_Scripting_Prevention_Cheat_Sheet.html)를 참고합니다.

이 저장소 실습은 실제 인증 정보 읽기나 외부 전송을 하지 않습니다. 다음 강의에서 가짜 저장소로 ‘왜 키가 읽힐 수 있는가’를 모델링합니다.

참고: [42강](https://www.slog.gg/p/14181#42강).
