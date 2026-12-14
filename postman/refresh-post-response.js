// 재발급 응답의 raw JWT를 다음 요청에 사용합니다. 토큰을 로그에 출력하지 않습니다.
const refreshed = pm.response.headers.get('Authorization');
if (typeof refreshed === 'string' && refreshed.trim() !== '') {
  pm.collectionVariables.set('accessToken', refreshed);
}
