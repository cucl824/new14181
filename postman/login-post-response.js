// 로그인 성공의 두 인증 값이 모두 유효할 때 함께 갱신합니다.
if (pm.response.code !== 200) return;
let body;
try { body = pm.response.json(); } catch { return; }
const apiKey = body?.data?.apiKey;
const accessToken = body?.data?.accessToken;
if (typeof apiKey !== 'string' || apiKey.trim() === '') return;
if (typeof accessToken !== 'string' || accessToken.trim() === '') return;
pm.collectionVariables.set('apiKey', apiKey);
pm.collectionVariables.set('accessToken', accessToken);
