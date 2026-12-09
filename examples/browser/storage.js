const key = 'new14181.study.count'
let memoryCount = 0
let storedCount = 0
const memoryOutput = document.querySelector('#memory-count')
const storedOutput = document.querySelector('#stored-count')
const message = document.querySelector('#message')
try {
  const value = Number(localStorage.getItem(key) || 0)
  storedCount = Number.isSafeInteger(value) && value >= 0 ? value : 0
} catch { message.textContent = '이 환경에서는 localStorage를 사용할 수 없습니다.' }
function render() { memoryOutput.textContent = memoryCount; storedOutput.textContent = storedCount }
document.querySelector('#memory-increase').addEventListener('click', () => { memoryCount++; render() })
document.querySelector('#stored-increase').addEventListener('click', () => {
  try { localStorage.setItem(key, String(storedCount + 1)); storedCount++; render() }
  catch { message.textContent = '저장하지 못했습니다. 브라우저 저장소 설정을 확인해 주세요.' }
})
document.querySelector('#reset').addEventListener('click', () => {
  try { localStorage.removeItem(key); storedCount = 0; memoryCount = 0; render() }
  catch { message.textContent = '저장 값을 지우지 못했습니다.' }
})
render()
