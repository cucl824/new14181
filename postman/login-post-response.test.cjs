const test = require('node:test')
const assert = require('node:assert/strict')
const fs = require('node:fs')
const path = require('node:path')

const source = fs.readFileSync(path.join(__dirname, 'login-post-response.js'), 'utf8')
const execute = new Function('pm', source)

function run(code, body, jsonError = false) {
  const values = { apiKey: 'previous-key' }
  let parsed = false
  execute({
    response: { code, json() { parsed = true; if (jsonError) throw Error('Invalid JSON'); return body } },
    collectionVariables: { set(key, value) { values[key] = value } },
  })
  return { ...values, parsed }
}

test('성공 응답의 apiKey를 컬렉션 변수에 저장한다', () => {
  assert.equal(run(200, { data: { apiKey: 'new-key' } }).apiKey, 'new-key')
})
test('로그인 실패 응답은 파싱하지 않고 기존 키를 보존한다', () => {
  assert.deepEqual(run(401, null), { apiKey: 'previous-key', parsed: false })
})
test('키가 없는 성공 응답은 기존 키를 지우지 않는다', () => {
  assert.equal(run(200, { data: {} }).apiKey, 'previous-key')
})
test('잘못된 JSON 응답은 기존 키를 보존한다', () => {
  assert.equal(run(200, null, true).apiKey, 'previous-key')
})
test('공백이나 문자열이 아닌 키는 저장하지 않는다', () => {
  for (const apiKey of ['', '  ', 123, null]) {
    assert.equal(run(200, { data: { apiKey } }).apiKey, 'previous-key')
  }
})
test('실제 컬렉션에도 동일한 스크립트를 포함한다', () => {
  const collection = JSON.parse(fs.readFileSync(path.join(__dirname, 'new14181.postman_collection.json'), 'utf8'))
  const login = collection.item.find(item => item.name === '로그인')
  const embedded = login.event.find(event => event.listen === 'test').script.exec.join('\n')
  assert.ok(embedded.endsWith(source.trimEnd()))
  assert.equal(collection.variable.find(variable => variable.key === 'apiKey').value, '')
})
