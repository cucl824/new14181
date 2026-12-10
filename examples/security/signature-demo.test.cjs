const test = require('node:test')
const assert = require('node:assert/strict')
const { sign, verify } = require('./signature-demo.cjs')
const text = JSON.stringify({ id: 1, username: 'sample' })
const key = 'local-signature-demo-only'
test('같은 데이터와 키는 서명 검증을 통과한다', () => {
  assert.equal(verify(text, sign(text, key), key), true)
})
test('원문 변경이나 다른 키는 검증에 실패한다', () => {
  const signature = sign(text, key)
  assert.equal(verify(text.replace('sample', 'other'), signature, key), false)
  assert.equal(verify(text, signature, 'different-local-key'), false)
})
test('잘못된 서명 형식도 예외 없이 거부한다', () => {
  for (const signature of ['', '123', 'z'.repeat(64), null]) assert.equal(verify(text, signature, key), false)
})
