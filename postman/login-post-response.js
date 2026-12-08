// 로그인 성공 시에만 Postman 컬렉션 변수를 갱신합니다.
if (pm.response.code !== 200) return;

let body;
try {
  body = pm.response.json();
} catch {
  return;
}

const apiKey = body?.data?.apiKey;
if (typeof apiKey !== 'string' || apiKey.trim() === '') return;

pm.collectionVariables.set('apiKey', apiKey);
