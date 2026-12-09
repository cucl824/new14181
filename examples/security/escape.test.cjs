const test = require('node:test')
const assert = require('node:assert/strict')
const { escapeHtmlText } = require('./escape.cjs')
test('HTML 특수문자를 텍스트로 표현한다', () => {
  assert.equal(escapeHtmlText('<b title="x&y">안녕</b>'), '&lt;b title=&quot;x&amp;y&quot;&gt;안녕&lt;/b&gt;')
})
test('태그 모양의 입력도 실행 없이 문자열로 처리한다', () => {
  const result = escapeHtmlText('<img src=x onerror="alert(1)">')
  assert.equal(result.includes('<'), false)
  assert.equal(result.includes('>'), false)
  assert.ok(result.includes('&lt;img'))
})
