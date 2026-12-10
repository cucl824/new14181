const test = require('node:test')
const assert = require('node:assert/strict')
const fs = require('node:fs')
const path = require('node:path')
const source = fs.readFileSync(path.join(__dirname, 'login-post-response.js'), 'utf8')
const execute = new Function('pm', source)
function run(code, body, jsonError = false) {
  const values = { apiKey: 'previous-key', accessToken: 'previous-token' }
  let parsed = false
  execute({ response: { code, json() { parsed = true; if (jsonError) throw Error('Invalid JSON'); return body } }, collectionVariables: { set(key, value) { values[key] = value } } })
  return { ...values, parsed }
}
test('성공한 로그인에서 두 인증 값을 함께 갱신한다', () => {
  assert.deepEqual(run(200, { data: { apiKey: 'new-key', accessToken: 'new-token' } }), { apiKey: 'new-key', accessToken: 'new-token', parsed: true })
})
test('로그인 실패 응답은 파싱하지 않고 기존 값을 유지한다', () => {
  assert.deepEqual(run(401, null), { apiKey: 'previous-key', accessToken: 'previous-token', parsed: false })
})
test('API Key가 없으면 두 값 모두 유지한다', () => {
  const r = run(200, { data: { accessToken: 'new-token' } }); assert.equal(r.apiKey, 'previous-key'); assert.equal(r.accessToken, 'previous-token')
})
test('Access Token이 없으면 키만 부분 갱신하지 않는다', () => {
  const r = run(200, { data: { apiKey: 'new-key' } }); assert.equal(r.apiKey, 'previous-key'); assert.equal(r.accessToken, 'previous-token')
})
test('잘못된 JSON도 기존 인증 값을 지우지 않는다', () => {
  const r = run(200, null, true); assert.equal(r.apiKey, 'previous-key'); assert.equal(r.accessToken, 'previous-token')
})
test('공백이나 문자열이 아닌 인증 값은 저장하지 않는다', () => {
  for (const invalid of ['', '  ', 123, null]) {
    for (const data of [{ apiKey: invalid, accessToken: 'valid' }, { apiKey: 'valid', accessToken: invalid }]) {
      const r = run(200, { data }); assert.equal(r.apiKey, 'previous-key'); assert.equal(r.accessToken, 'previous-token')
    }
  }
})
test('컬렉션은 같은 로그인 스크립트와 비어 있는 공유 변수를 사용한다', () => {
  const c = JSON.parse(fs.readFileSync(path.join(__dirname, 'new14181.postman_collection.json'), 'utf8'))
  assert.ok(c.item.find(i => i.name === '로그인').event.find(e => e.listen === 'test').script.exec.join('\n').endsWith(source.replace(/^\uFEFF/, '').trimEnd()))
  for (const name of ['apiKey', 'accessToken']) assert.equal(c.variable.find(v => v.key === name).value, '')
})
