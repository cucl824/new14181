// 외부 통신이나 실제 브라우저 저장소를 사용하지 않는 가상 모델입니다.
const keyName = 'new14181.study.fakeKey'
function simulateSameOriginScript(fakeStorage) {
  const value = fakeStorage.getItem(keyName)
  if (value !== null && !value.startsWith('demo-only-')) throw Error('Use fake demo values only')
  return { readable: value !== null, value }
}
function createFakeStorage(value) {
  const values = new Map(value == null ? [] : [[keyName, value]])
  return { getItem(name) { return values.get(name) ?? null } }
}
if (require.main === module) {
  for (const [viewer, value] of [['로그인 전', null], ['가상 회원 A', 'demo-only-user-a'], ['가상 회원 B', 'demo-only-user-b']]) {
    console.log({ viewer, ...simulateSameOriginScript(createFakeStorage(value)) })
  }
}
module.exports = { simulateSameOriginScript, createFakeStorage }
