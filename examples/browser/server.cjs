const http = require('node:http')
const fs = require('node:fs/promises')
const path = require('node:path')
const root = __dirname
function createStudyServer() {
  return http.createServer(async (req, res) => {
    res.setHeader('Cache-Control', 'no-store')
    res.setHeader('X-Content-Type-Options', 'nosniff')
    res.setHeader('Content-Security-Policy', "default-src 'self'; script-src 'self'; style-src 'self' 'unsafe-inline'; connect-src 'self'; object-src 'none'; base-uri 'none'; frame-ancestors 'none'")
    if (req.method === 'POST' && req.url === '/http-only-cookie') {
      res.setHeader('Set-Cookie', 'studyHttpOnly=demo-only; Path=/; HttpOnly; SameSite=Lax')
      res.setHeader('Content-Type', 'application/json; charset=utf-8')
      res.end(JSON.stringify({ ready: true }))
      return
    }
    if (req.method === 'GET' && req.url.split('?')[0] === '/cookie-echo') {
      const cookies = req.headers.cookie || ''
      res.setHeader('Content-Type', 'application/json; charset=utf-8')
      const names = new Set(cookies.split(';').map(item => item.trim().split('=')[0]))
      res.end(JSON.stringify({ studyCookieReceived: names.has('studyCookie'), studyHttpOnlyReceived: names.has('studyHttpOnly') }))
      return
    }
    if (!['GET', 'HEAD'].includes(req.method)) { res.writeHead(405); res.end(); return }
    try {
      const pathname = decodeURIComponent(new URL(req.url, 'http://localhost').pathname)
      const file = path.resolve(root, '.' + (pathname === '/' ? '/storage.html' : pathname))
      const relative = path.relative(root, file)
      const types = { '.html': 'text/html; charset=utf-8', '.js': 'text/javascript; charset=utf-8', '.css': 'text/css; charset=utf-8' }
      const type = types[path.extname(file)]
      if (relative.startsWith('..') || path.isAbsolute(relative) || !type) { res.writeHead(404); res.end(); return }
      const content = await fs.readFile(file)
      res.setHeader('Content-Type', type)
      res.end(req.method === 'HEAD' ? undefined : content)
    } catch { res.writeHead(404); res.end() }
  })
}
if (require.main === module) {
  const port = Number(process.env.STUDY_PORT || 18181)
  if (!Number.isInteger(port) || port < 1 || port > 65535) throw Error('Invalid STUDY_PORT')
  createStudyServer().listen(port, '127.0.0.1', () => console.log(`Local study: http://127.0.0.1:${port}`))
}
module.exports = { createStudyServer }
