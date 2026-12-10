const crypto = require('node:crypto')
// 서명 원리만 보여 주는 실습입니다. JWT 구현이나 서버 인증 코드가 아닙니다.
function sign(text, secret) {
  return crypto.createHmac('sha256', secret).update(text, 'utf8').digest('hex')
}
function verify(text, signature, secret) {
  if (typeof signature !== 'string' || !/^[0-9a-f]{64}$/i.test(signature)) return false
  const expected = Buffer.from(sign(text, secret), 'hex')
  const received = Buffer.from(signature, 'hex')
  return crypto.timingSafeEqual(expected, received)
}
if (require.main === module) {
  const secret = 'local-signature-demo-only'
  const data = JSON.stringify({ id: 1, username: 'sample' })
  const signature = sign(data, secret)
  console.log({ original: verify(data, signature, secret), changed: verify(data.replace('sample', 'other'), signature, secret) })
}
module.exports = { sign, verify }
