const test=require('node:test'),assert=require('node:assert/strict'),fs=require('node:fs'),path=require('node:path');
const source=fs.readFileSync(path.join(__dirname,'refresh-post-response.js'),'utf8');const runScript=new Function('pm',source);
function run(value){let token='previous-token';runScript({response:{headers:{get:name=>name==='Authorization'?value:null}},collectionVariables:{set:(name,v)=>{assert.equal(name,'accessToken');token=v}}});return token;}
test('재발급 응답 헤더가 있으면 다음 Access Token을 갱신한다',()=>assert.equal(run('new-signed-token'),'new-signed-token'));
test('헤더가 없거나 공백이면 기존 값을 유지한다',()=>{for(const value of [null,undefined,'','   '])assert.equal(run(value),'previous-token')});
test('컬렉션도 같은 재발급 스크립트를 사용한다',()=>{const c=JSON.parse(fs.readFileSync(path.join(__dirname,'new14181.postman_collection.json'),'utf8'));const actual=c.event.find(e=>e.listen==='test').script.exec.join('\n');assert.equal(actual.trim(),source.replace(/^\uFEFF/,'').trim())});
