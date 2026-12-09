const result = document.querySelector('#result')
document.querySelector('#prepare-cookie').addEventListener('click', () => {
  document.cookie = 'studyCookie=demo-only; Path=/; SameSite=Lax'
  result.textContent = '가상 쿠키를 준비했습니다.'
  renderVisibleCookies()
})
async function showCookieRequest(label, options) {
  try {
    const response = await fetch('/cookie-echo', options)
    if (!response.ok) throw Error(`HTTP ${response.status}`)
    const data = await response.json()
    result.textContent = `${label}\n서버가 studyCookie를 받음: ${data.studyCookieReceived}\n서버가 studyHttpOnly를 받음: ${data.studyHttpOnlyReceived}`
  } catch (error) { result.textContent = `요청 실패: ${error.message}` }
}
document.querySelector('#send-default').addEventListener('click', () => showCookieRequest('기본 요청', {}))
document.querySelector('#send-omit').addEventListener('click', () => showCookieRequest('credentials: omit', { credentials: 'omit' }))

function renderVisibleCookies() {
  const names = document.cookie.split(';').map(value => value.trim().split('=')[0])
    .filter(name => ['studyCookie', 'studyHttpOnly'].includes(name))
  document.querySelector('#visible-cookies').textContent = `JS로 보이는 실습 쿠키: ${names.join(', ') || '없음'}`
}
document.querySelector('#clear-cookie').addEventListener('click', () => {
  document.cookie = 'studyCookie=; Max-Age=0; Path=/; SameSite=Lax'
  renderVisibleCookies()
  result.textContent = '가상 쿠키를 지웠습니다.'
})
renderVisibleCookies()
document.querySelector('#prepare-http-only').addEventListener('click', async () => {
  try {
    const response = await fetch('/http-only-cookie', { method: 'POST' })
    if (!response.ok) throw Error(`HTTP ${response.status}`)
    renderVisibleCookies()
    result.textContent = 'HttpOnly 가상 쿠키를 준비했습니다. JS 표시와 기본 요청 결과를 비교하세요.'
  } catch (error) { result.textContent = `쿠키 준비 실패: ${error.message}` }
})