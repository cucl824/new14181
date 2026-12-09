const test = require('node:test')
const assert = require('node:assert/strict')
const { simulateSameOriginScript, createFakeStorage } = require('./xss-simulation.cjs')
test('로그인 전 가상 저장소에는 읽을 키가 없다', () => {
  assert.deepEqual(simulateSameOriginScript(createFakeStorage(null)), { readable: false, value: null })
})
test('같은 실행 문맥의 스크립트는 JS 접근 가능한 가상 키를 읽는다', () => {
  assert.equal(simulateSameOriginScript(createFakeStorage('demo-only-user-a')).value, 'demo-only-user-a')
})
test('서로 다른 가상 방문자는 각각의 저장 값을 가진다', () => {
  assert.notEqual(simulateSameOriginScript(createFakeStorage('demo-only-user-a')).value,
    simulateSameOriginScript(createFakeStorage('demo-only-user-b')).value)
})
