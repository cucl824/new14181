const test = require('node:test')
const assert = require('node:assert/strict')
const { createStudyServer } = require('./server.cjs')
async function withServer(action) {
  const server = createStudyServer()
  await new Promise(resolve => server.listen(0, '127.0.0.1', resolve))
  try { await action(`http://127.0.0.1:${server.address().port}`) }
  finally { await new Promise(resolve => server.close(resolve)) }
}
test('쿠키 확인 응답은 실습 쿠키 수신 여부만 공개한다', async () => {
  await withServer(async base => {
    const response = await fetch(`${base}/cookie-echo`, { headers: { Cookie: 'studyCookie=demo-only; apiKey=unrelated-secret' } })
    const text = await response.text()
    assert.equal(JSON.parse(text).studyCookieReceived, true)
    assert.equal(text.includes('unrelated-secret'), false)
    assert.equal(text.includes('apiKey'), false)
  })
})
test('경로 우회와 서버 코드 다운로드를 차단한다', async () => {
  await withServer(async base => {
    assert.equal((await fetch(`${base}/..%2f..%2fpostman/login-post-response.js`)).status, 404)
    assert.equal((await fetch(`${base}/server.cjs`)).status, 404)
  })
})
test('정적 페이지는 POST로 변경할 수 없다', async () => {
  await withServer(async base => assert.equal((await fetch(`${base}/storage.html`, { method: 'POST' })).status, 405))
})
