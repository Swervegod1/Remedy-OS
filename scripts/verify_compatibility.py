"""Run from project root. Desktop checks only."""
from pathlib import Path
from playwright.sync_api import sync_playwright
from shutil import which
import zipfile,os,subprocess
with sync_playwright() as pw:
 b=pw.chromium.launch(executable_path=os.getenv("CHROME"),args=["--disable-gpu"])
 p=b.new_page(viewport=dict(width=390,height=844))
 errors=[]; net=[]
 p.on('pageerror',lambda e:errors.append(str(e)))
 p.on('request',lambda r:net.append(r.url) if r.url.startswith('http') else None)
 p.set_default_timeout(3500)
 p.goto(Path('web/index.html').resolve().as_uri())
 def tap(t):p.get_by_role('button',name=t).first.click()
 def check(t):p.get_by_text(t,exact=False).first.wait_for()
 check('The string test')
 assert p.evaluate('document.documentElement.scrollWidth<=innerWidth')
 p.screenshot(path='out/home.png')
 p.pdf(path='out/worksheet.pdf',format="Letter",margin={x:"18mm" for x in ['top','bottom','left','right']})
 tap('Self-test');check('PASS')
 tap('Begin');tap('Go dark');tap('I’m back');tap('Explain');check('six positive')
 tap('sensor simulator');check('Practice readings');tap('End session')
 tap('Begin');tap('Go dark');tap('I’m back')
 for i,x in enumerate([10,10,20,63,30,94]):p.fill('#n'+str(i),str(x))
 tap('Explain');p.fill('textarea','Doubling width doubles the wrap. Slack adds length.');p.check('input[type=checkbox]');tap('Check evidence');check('Try one change')
 tap('Review evidence');p.fill('#n1','31.4');tap('Explain');p.check('input[type=checkbox]');tap('Check evidence');check('Lesson complete')
 tap('Save & lock')
 def auth(t,x='sample-test-password'):
  p.fill('input[type=password]',x);tap(t)
 auth('Save checkpoint');check('Locked.')
 assert 'Doubling' not in p.evaluate('localStorage.aegis1')
 p.reload();tap('Vault');auth('Unlock','wrong-test-password');check('Check your passphrase')
 auth('Unlock');check('Lesson complete')
 tap('Vault');auth('Delete saved');check('Checkpoint deleted')
 assert not p.evaluate('localStorage.aegis1')
 assert not errors and not net,(errors,net)
 print('PASS Chromium mobile viewport, self-test, worksheet generation, invalid inputs, practice label, hint, correction, review, vault, reload, rejection, deletion, no HTTP requests')
 b.close()
apk='out/AEGIS-Home.apk'
if Path(apk).exists():
 with zipfile.ZipFile(apk) as z:
  assert z.read('assets/index.html')==Path('web/index.html').read_bytes()
  assert 'classes.dex' in z.namelist()
 tools=Path(os.environ['TOOLS'])/'android-15'
 subprocess.run([tools/'apksigner','verify',apk],check=True)
 assert b'android.permission.INTERNET' not in subprocess.check_output([tools/'aapt','dump','permissions',apk])
 print('PASS APK signature, payload match, no INTERNET permission')
else:print('SKIP APK not built')
print('UNTESTED Android runtime, ProDesk hardware, sensors, VM, cloud')
