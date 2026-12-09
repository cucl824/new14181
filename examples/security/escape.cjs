// HTML의 일반 텍스트 위치를 위한 escape 실습입니다. HTML sanitizer가 아닙니다.
function escapeHtmlText(value) {
  const replacements = { '&': '&amp;', '<': '&lt;', '>': '&gt;', '"': '&quot;', "'": '&#39;' }
  return String(value ?? '').replace(/[&<>"']/g, character => replacements[character])
}
module.exports = { escapeHtmlText }
