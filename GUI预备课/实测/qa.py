from pathlib import Path
import subprocess
O=Path('outputs/特工训练营_HTML/GUI预备课/实测');O.mkdir(exist_ok=True)
def run(args,name):
 p=subprocess.run(args,capture_output=True,text=True);(O/(name+'.txt')).write_text(p.stdout+p.stderr);print(name,p.stdout,p.stderr,flush=True);assert p.returncode==0,name
run(['javac','--release','17','-encoding','UTF-8','-cp','work/prep-course/classes/1:work/prep-course/classes/2','-d','work/prep-course/classes','work/prep-course/PrepSmoke.java'],'真实窗口验收编译')
run(['java','-cp','work/prep-course/classes:work/prep-course/classes/1:work/prep-course/classes/2','PrepSmoke'],'真实窗口验收')
run(['python3','work/prep-course/render.py'],'两课HTML构建')
run(['python3','work/gui-course/package.py'],'课程总包构建')
run(['node','work/prep-course/browser.cjs'],'浏览器验收')
