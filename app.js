'use strict';
const stages=['任务简报','迁移定位','知识点一','迁移对照','知识点二','阶段成果','知识点三','迁移验收','预测挑战','方法实现','界面预览','Java实验','缺陷诊断','修复验证','同题分层','共同验收','设计辨析','迁移挑战'];
const $=s=>document.querySelector(s), esc=s=>String(s).replace(/[&<>"']/g,c=>({'&':'&amp;','<':'&lt;','>':'&gt;','"':'&quot;',"'":'&#39;'}[c]));
let current=-1,page=0,reading=false;
const memoryStore=new Map();
const store={get(k){if(memoryStore.has(k))return memoryStore.get(k);try{return localStorage.getItem(k)}catch{return null}},set(k,v){memoryStore.set(k,String(v));try{localStorage.setItem(k,v)}catch{}}};
const code=s=>{const tokens=/(\/\/[^\n]*|"(?:\\.|[^"\\])*"|\b(?:public|private|static|class|int|boolean|void|new|return|if|else|while|for|try|catch|throw|throws|true|false|import)\b)/g;return s.split(tokens).map(x=>x.startsWith('//')?`<span class="comment">${esc(x)}</span>`:x.startsWith('"')?`<span class="str">${esc(x)}</span>`:/^(public|private|static|class|int|boolean|void|new|return|if|else|while|for|try|catch|throw|throws|true|false|import)$/.test(x)?`<span class="kw">${x}</span>`:esc(x)).join('')};
function nav(query=''){const q=query.toLowerCase();$('#lessons').innerHTML=prepNav(q)+COURSE.filter(l=>[l.title,l.code,l.layers.contract,l.layers.challenge,...l.goals,...l.concepts.flat(),l.gui.stage>=10?"多线程 EDT SwingWorker":"",l.gui.stage>=7?"IO 文件读写":""].join(' ').toLowerCase().includes(q)).map(l=>`<button data-lesson="${l.id-1}" class="${l.id-1===current?'active':''}"><span class="num">${String(l.id).padStart(2,'0')}</span><span>${l.title}<small>${l.id>=6?'45分钟 · 18页':'已完成课程 · 18页'}</small></span></button>`).join('');}
function home(){document.body.classList.remove('prep-mode','lesson01-present');current=-1;reading=false;document.body.classList.remove('reading');nav($('#search').value);$('#breadcrumb').textContent='课程总览';$('#main').innerHTML=`<section class="hero"><div><p class="eyebrow">MISSION: OBJECT-ORIENTED JAVA</p><h1>特工训练营<br>从终端一步步走向图形应用</h1><p>从已经写过的Agent档案和基础方法出发：先显示捷风的姓名、血量，再点击受伤按钮，调用原方法并刷新标签。熟练以后，再逐步扩展后续功能。</p><button data-lesson="5">继续第06课：新增特工档案 →</button><p><a style="color:#bcece2" href="#lesson=1&page=1">回顾第01课：从Agent到窗口</a></p></div></section><div class="focus"><b>预备课可按需回顾：</b>从创建窗口、简单方法调用，到按钮、输入与反馈。适用于职高高三；每课45分钟、18页，不要求先学控制器和多线程。</div><div class="prep-grid"><a href="#prep=1"><b>预备01 · 认识与创建窗口</b><p>创建、标题、大小、居中、显示、添加欢迎标签。</p></a><a href="#prep=2"><b>预备02 · 按钮与窗口操作</b><p>点击、读取当前输入、设置反馈、判断空白与清空恢复。</p></a></div><div class="section-heading"><h2>已完成01–05课；从06课开始20次45分钟课</h2><span class="sub">预备36页＋主课450页 · GUI / IO / HTTP / 多线程</span></div><div class="course-grid">${COURSE.map(l=>`<a class="course-link" href="#lesson=${l.id}&page=1"><b>MISSION ${String(l.id).padStart(2,'0')}</b><h3>${l.title}</h3><p>${esc(l.goals[0])}</p></a>`).join('')}</div><p><a download="01课_从已有Agent到窗口_授课说明.md" href="${fileHref('01课_从已有Agent到窗口_授课说明.md')}">下载01课授课说明</a> · <a download="第01课_GUI项目.zip" href="${fileHref('GUI项目/第01课_GUI项目.zip')}">下载新版01课Java项目</a></p><p><a download="06-25课_45分钟授课路线.txt" href="${fileHref('06-25课_45分钟授课路线.txt')}">下载06–25课45分钟授课路线</a> · <a download="特工训练营_25课最终作品.zip" href="${fileHref('应用程序/特工训练营_25课最终作品.zip')}">下载25课最终参考作品（JAR与源码）</a></p><div class="focus">每课任选Practice自主起点或Supported提示起点，提交同一个核心功能，通过同一组验收。使用提示不扣分，按任务完成情况流动。核心核验后，挑战围绕原项目增加约束、比较设计并证明回归。</div><details><summary>课程来源与 Java 语法参考</summary><p>基于原12份PPT的对象、构造、封装、集合与异常基础，重构为GUI工程主线。原12课已扩展为25课，每课18页；原稿共183页，仅作来源备查，当前源码以本版Java GUI项目为准。</p><p>语法参考：<a href="https://docs.oracle.com/en/java/javase/17/docs/api/java.desktop/javax/swing/SwingWorker.html" target="_blank" rel="noreferrer">SwingWorker</a>、<a href="https://docs.oracle.com/en/java/javase/17/docs/api/java.net.http/java/net/http/HttpClient.html" target="_blank" rel="noreferrer">HttpClient</a>、<a href="https://docs.oracle.com/en/java/javase/17/docs/api/java.desktop/javax/swing/JTable.html" target="_blank" rel="noreferrer">JTable</a>、<a href="https://docs.oracle.com/javase/specs/jls/se17/html/jls-8.html" target="_blank" rel="noreferrer">类、方法与构造方法</a>、<a href="https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/Random.html" target="_blank" rel="noreferrer">Random</a>、<a href="https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/util/ArrayList.html" target="_blank" rel="noreferrer">ArrayList</a>、<a href="https://docs.oracle.com/en/java/javase/17/docs/api/java.base/java/nio/file/Files.html" target="_blank" rel="noreferrer">Files</a>（Oracle Java 17 API）。课程游戏规则是教学约定。</p><a href="课程原稿提取.json">查看183页原稿文本</a></details>`;$('#progressLabel').textContent='2课时预备＋25次主课';$('#progressBar').style.width='0';$('#prev').disabled=true;$('#next').disabled=false;$('#readMode').textContent='阅读模式';applyCourseFont();}
function go(i,p=0){location.hash=`lesson=${i+1}&page=${p+1}`;}
function route(){document.querySelector('#call-flow-dialog')?.close();const prep=location.hash.match(/^#prep=([12])$/);if(prep)return prepView(Number(prep[1]));const m=location.hash.match(/lesson=(\d+)(?:&page=(\d+))?/);if(!m)return home();const i=Number(m[1])-1,p=Number(m[2]||1)-1;if(i<0||i>=COURSE.length||p<0||p>=stages.length)return home();current=i;page=p;render();}
function render(){document.body.classList.remove('prep-mode');const l=COURSE[current];document.body.classList.toggle('lesson01-present',!!l.beginner&&!reading);const labels=l.beginner?l.beginner.pages.map(p=>p.label):stages;nav($('#search').value);$('#breadcrumb').textContent=`第 ${String(l.id).padStart(2,'0')} 次课 / ${l.title}`;document.body.classList.toggle('reading',reading);$('#readMode').textContent=reading?'逐页模式':'阅读模式';$('#main').innerHTML=`<div class="chapter-top"><span class="chapter-number">${String(l.id).padStart(2,'0')}</span><div><p class="eyebrow">WEEK ${l.week} / JAVA TRAINING CAMP</p><h2 style="margin:0">${l.title}</h2></div></div><div class="stage-nav">${labels.map((s,n)=>`<button class="${n===page?'active':''}" data-go="${current},${n}">${String(n+1).padStart(2,'0')} ${s}</button>`).join('')}</div>`+(reading?labels.map((s,n)=>`<section class="read-section"><p class="eyebrow">${String(n+1).padStart(2,'0')} / ${s}</p>${section(l,n)}</section>`).join(''):section(l,page));$('#progressLabel').textContent=`第 ${l.id} 课 · ${page+1} / ${stages.length} 页`;$('#progressBar').style.width=((page+1)/stages.length*100)+'%';$('#prev').disabled=false;$('#next').disabled=current===COURSE.length-1&&page===stages.length-1;store.set('agent-course-position',`${current},${page}`);if($('#gui-lab'))renderGuiLab();if($('#simple-hp')){simpleAgentHp=200;simpleAgentClicks=0;}if(l.beginner?.trace){window._sequenceSteps=window._sequenceSteps||{};window._sequenceSteps[l.id]=-1;}applyCourseFont();if(l.beginner&&!reading)layoutLesson01();window.scrollTo({top:0,behavior:'instant'});}
function answerBox(text,label='展开参考答案') {
    return `<details class="answer-block"><summary>${label}</summary><pre class="output">${esc(text)}</pre></details>`;
}
function workBox(l,key,placeholder) {
    return `<textarea class="work-answer" data-work="${l.id}-${key}" aria-label="${esc(placeholder)}" placeholder="${esc(placeholder)}">${esc(store.get('work-'+l.id+'-'+key)||'')}</textarea><p class="saved">记录保存在本机浏览器。先独立完成，再展开核对。</p>`;
}
function availableSources(l){return [...(l.transition?.files||[]),...l.project.files.filter(f=>!l.transition?.files.some(v=>v.name===f.name))];}
function sourceFile(l, name) {
    if(name === l.advanced.bugFile) return {name,code:l.advanced.debug[0]};
    return availableSources(l).find(f=>f.name===name) || l.project.files.find(f=>f.name===l.project.entry+'.java');
}
function sourceHref(l,name) { return fileHref(l.transition?.files.find(f=>f.name===name)?.path || l.project.folder+'/'+name); }
function fileHref(path) { return typeof EMBED_FILES==='object' && EMBED_FILES[path] ? EMBED_FILES[path] : path; }
function projectLinks(l) { return bridgeLinks(l)+`<p class="project-download"><a download="第${String(l.id).padStart(2,'0')}课_完整Java项目.zip" href="${fileHref(l.project.zip)}">下载本课完整项目 ZIP</a><span> JDK17+ · 解压后在本课目录编译，完整项目之间分别运行</span></p>`; }
function sourceInner(l,name,scope='完整文件',stageIndex=page,showAnswer=false) {
    const original=sourceFile(l,name),solution=[9,14].includes(stageIndex)?l.beginner?.todoSolutions?.[original.name]:null;
    const f=showAnswer&&solution?{...original,code:solution.code}:original,className=f.name.replace('.java','');
    scope=scope.replace(/^class\s+\w+\s*>\s*/, '');
    const lines=f.code.replace(/\n$/,'').split('\n');
    const mark=l.beginner?.pages[stageIndex], changed=showAnswer&&solution?solution.highlights:(mark?.highlights?.[f.name]||[]);
    const viewSources=l.id>=3&&stageIndex===14?availableSources(l).filter(v=>v.name===l.layers.challengeFile):l.id>=3&&stageIndex===9?availableSources(l).filter(v=>/^(Practice|Supported)/.test(v.name)||['Agent.java','TrainingTask.java'].includes(v.name)):availableSources(l);
    return `<div class="source-header"><div><b>${esc(f.name)}</b><small>位置：${esc(f.name)} → class ${esc(className)} → ${esc(scope)}</small>${showAnswer&&solution?.explanation?`<small class="change-caption">${esc(solution.explanation)}</small>`:''}${changed.length?`<small class="change-caption">${esc(showAnswer&&solution?'答案：高亮处为补齐语句；下载与原练习保持TODO':mark.changeCaption)} · ${changed.length}行高亮</small>`:''}</div>${solution?`<button class="exercise-answer-button" data-source-answer="${esc(f.name)}" data-answer-open="${showAnswer}" aria-expanded="${showAnswer}">${showAnswer?'收起答案':'答案'}</button>`:''}<a download="${esc(f.name)}" href="${f.name===l.advanced.bugFile?'data:text/plain;charset=utf-8,'+encodeURIComponent(f.code):sourceHref(l,f.name)}">下载此文件</a></div><div class="source-toolbar"><label>切换项目文件 <select data-source-select aria-label="切换完整Java文件">${viewSources.map(v=>`<option value="${v.name}" ${v.name===f.name?'selected':''}>${v.name}</option>`).join('')}${f.name===l.advanced.bugFile&&!availableSources(l).some(v=>v.name===f.name)?`<option selected value="${f.name}">${f.name}（故障案例）</option>`:''}</select></label><span>${lines.length} 行完整源码 · 可在代码区滚动</span><button data-copy-file="${esc(f.name)}">复制完整文件</button></div><div class="structure-legend"><span>类型声明 class</span><span>构造方法：同类名、无返回类型</span><span>普通方法：有返回类型</span><span>main：程序入口</span></div><pre class="source-code"><code>${lines.map((line,i)=>{let kind='';if(/\bclass\s+\w+/.test(line))kind=' declaration';else if(new RegExp('public\\s+'+className+'\\s*\\(').test(line))kind=' constructor';else if(/static\s+void\s+main/.test(line))kind=' entry';return `<span data-line="${i+1}" class="source-line${kind}${changed.includes(i+1)?' changed-line':''}"${changed.includes(i+1)?' title="本阶段重点或修改行"':''}><i>${i+1}</i><span>${code(line)||' '}</span></span>`}).join('')}</code></pre>`;
}
function sourceViewer(l,name,scope,stageIndex=page) { return `<section class="code-frame" data-lesson-source="${l.id}" data-stage="${stageIndex}" data-scope="${esc(scope||'完整文件')}">${sourceInner(l,name,scope,stageIndex)}</section>`; }
function roleFor(name) {
    const roles={"CampApp.java": "main与EDT入口、主题配置和顶层窗口启动", "CampFrame.java": "查询、表格、表单及事件绑定；IO与后台任务的界面协调", "CourseActions.java": "可替换的GUI核心操作，接入Practice或Supported", "AgentProfile.java": "不可变档案对象、完整构造与字段约束", "ProfileService.java": "稳定ID、联合查询、整批替换与版本提交", "ProfileTableModel.java": "JTable行列数据、类型、刷新与模型行映射", "ProfileRepository.java": "UTF8 Properties完整读写与候选恢复", "CsvRepository.java": "CSV转义、状态解析与整批导入校验", "Mission.java": "HTTP任务的不可变数据与字段校验", "MissionApi.java": "HttpClient请求、状态码、超时与协议解析", "DemoApiServer.java": "本地真实HTTP服务，无需外网", "TrainingWorker.java": "后台计算、publish/process、done与取消", "StudentActions.java": "将自主核心方法接入真实GUI事件", "SupportedActions.java": "将同题提示骨架接入同一GUI事件", "ReferenceActions.java": "教师参考核心方法接入同一GUI事件"};
    if(roles[name])return roles[name];
    if(/^CoreChecks|^SupportedChecks|^ReferenceChecks/.test(name))return "开发验收工具；不作为终端产品";
    if(/^Probe/.test(name))return "启动GUI进行状态预测与观察";
    if(/^Practice|^Supported/.test(name))return "同一GUI核心方法的两种学生起点";
    if(/^Solution/.test(name))return "完整教师参考实现，main启动GUI";
    return "同一应用的深化工作区";
}
function advancedQuiz(l){return `<p class="eyebrow">DESIGN CHECK / 解释选择依据</p><h1>${esc(l.q)}</h1><div class="quiz-options">${l.opts.map((x,n)=>`<button data-answer="${n}"><b>${String.fromCharCode(65+n)}</b><span>${esc(x)}</span></button>`).join('')}</div><div id="quizFeedback" class="feedback" aria-live="polite"></div>${answerBox('答案：'+String.fromCharCode(65+l.correct)+'。'+l.explain)}`;}
function section(l,p) {
    if(l.beginner)return beginnerPage(l,p);
    const transition=transitionPage(l,p);if(transition!==null)return transition;
    const gui=guiPage(l,p);
    if(gui!==null)return gui;
    const layered=layeredPage(l,p);
    if(layered!==null) return layered;
    const a=l.advanced, f=a.focus, project=l.project;
    if([2,4,6].includes(p)){const k={2:0,4:1,6:2}[p],v=f[k];const image=null;return `<p class="eyebrow">CONCEPT ${k+1} / 规则与结构一起讲解</p><h1>${esc(v[0])}</h1><p class="lead">${esc(v[3])}</p>${sourceViewer(l,v[1],v[2])}<div class="focus"><b>教师追问：</b>${esc(v[4])}</div>${answerBox(v[5])}${image?`<details><summary>情境配图与对象对应</summary><img class="scene" src="assets/${image}.jpg" alt="${esc(l.title)}情境插画"><p class="caption">将图中角色、物品与本课对象及其字段对应。AI生成情境插画。</p></details>`:''}`;}
    if(p===3)return `<p class="eyebrow">COMPARE / 同一需求的不同设计</p><h1>方案比较与反例推演</h1><p class="lead">先解释每种写法表达什么，再给出会让它失效的输入或后续需求。答案需要同时说明好处与代价。</p><table class="trace"><thead><tr><th>方案</th><th>适用点或语义</th><th>代价或结果</th></tr></thead><tbody>${a.compare.map(r=>`<tr>${r.map(v=>`<td>${esc(v)}</td>`).join('')}</tr>`).join('')}</tbody></table><h3 class="spaced">用完整代码核对</h3>${sourceViewer(l,l.id===2?'ConstructorContrast.java':f[0][1],l.id===2?'构造方法与同名普通方法对照':f[0][2])}${l.id===2?answerBox('80\n20\nnew时执行构造方法，之后显式调用同名void普通方法才再次修改hp。','核对对照类实际输出'):''}<div class="focus">${esc(a.teacher[1])}</div>${workBox(l,'compare-v3','写出你选择的方案、一个反例及选择依据…')}`;
    if(p===7)return `<p class="eyebrow">STATE TRACE / 从入口追踪到对象状态</p><h1>调用顺序与状态推演</h1><p class="lead">为每一步说出：接收调用的对象、执行的方法、被读取的状态、发生的变化。区分快照数据与实时状态。</p><table class="trace"><thead><tr><th>前置状态</th><th>调用或阶段</th><th>结果与理由</th></tr></thead><tbody>${a.trace.map(r=>`<tr>${r.map(v=>`<td>${esc(v)}</td>`).join('')}</tr>`).join('')}</tbody></table>${workBox(l,'trace-v3','补充一行边界状态，并逐步推演调用顺序…')}<div class="focus">检查不变量：每次失败调用是否保留应保持的状态？每次成功调用的返回值是否与状态变化一致？</div>`;
    if(p===8)return `<p class="eyebrow">PREDICT / 多步调用与边界状态</p><h1>预测界面与状态</h1><p class="lead">先预测窗口、表格或进度条会怎样变化，再运行Probe观察。写出事件入口、目标对象及更新界面的线程。</p>${sourceViewer(l,a.probeFile,'class '+a.probeFile.replace('.java','')+' > main(String[])')}${workBox(l,'predict-v3','记录界面变化、事件调用及线程或API边界…')}${answerBox(a.probeOutput,'核对预期图形界面状态')}<p class="sub">运行：java ${a.probeFile.replace('.java','')}。依赖文件已包含在本课项目中。</p>`;
    if(p===12)return `<p class="eyebrow">DIAGNOSE / 把现象定位到职责与时序</p><h1>缺陷诊断与复现设计</h1><p class="lead">${esc(a.debug[1])}</p><ol class="list-clean"><li>指出负责该状态的类，以及应该发生变化的准确时机。</li><li>给出最小复现输入，分别写出正确预期与错误实际值。</li><li>说明为什么只看返回值或控制台提示可能漏掉问题。</li></ol><div class="focus">本课诊断重点：${esc(a.teacher[2])}</div>${workBox(l,'diagnosis-v3','缺陷位置、复现条件、预期与实际、需要检查的关联状态…')}`;
    if(p===13)return `<p class="eyebrow">REPAIR / 保留完整类与调用入口</p><h1>故障代码与修复验证</h1><p class="lead">故障现象：${esc(a.debug[1])}</p>${sourceViewer(l,a.bugFile,'故意含缺陷的完整类与main；需结合本课依赖')}${workBox(l,'repair-v3','写出最小修复与至少一个防止再次出现问题的用例…')}<details><summary>修复方向与验收依据</summary><p class="lead">${esc(a.debug[2])}</p><div class="focus">${esc(a.debug[3])}</div></details><p class="sub">故障案例位于项目“错误案例”子目录。它们故意存在编译或行为问题，请单独实验，勿与正确源码混合通配编译。</p>`;
    if(p===16)return advancedQuiz(l);
    if(p===17)return `<p class="eyebrow">TRANSFER / 在新规则下解释设计</p><h1>共同离堂检测与学习反思</h1><p class="lead">${esc(l.exit)}</p><textarea id="exitAnswer" aria-label="迁移挑战作答" placeholder="写出调用顺序、接口选择或反例，并说明理由…" class="work-answer">${esc(store.get('exit-v3-'+l.id)||'')}</textarea>${answerBox(l.answer,'核对参考思路')}${workBox(l,'tier-reflection-v1','本次使用了哪些提示？共同核心还缺哪条证据？下一步准备解决哪个问题？')}<div class="focus">${current<COURSE.length-1?'下一课：'+COURSE[current+1].title+'。比较下一课新增职责，保留本课源码和测试证据。':'作品交付：完整源码、环境与启动说明、失败复现记录、回归测试与个人设计说明。'}</div><details><summary>教师备查：原PPT文本</summary><p class="sub">以下为来源原文，可能包含旧版Python或Java混合写法；当前教学代码以完整Java项目为准。来源：${esc(l.source)}</p>${l.original.map(v=>`<p class="sub">原第${v.page}页：${esc(v.text)}</p>`).join('')}</details>`;
    return '';
}

function coreGateComplete(l) { return l.layers.gate.every((_,n)=>store.get(gateKey(l,n))==='1'); }
function commonBrief(l) { return `<div class="focus"><b>本课先过桥：</b>${esc(l.transition?.title||'')}。先完成第2、4、6、8页的迁移练习，再进入下列共同GUI核心；完整管理系统是后续成果参照。已有证据充分者可快速复验后继续深化。</div>`+`<div class="shared-contract"><p class="eyebrow">全班共同任务 · 同一验收标准</p><h3>${esc(l.layers.title)}</h3><p>${esc(l.layers.contract)}</p><p class="sub">核心入口：${esc(l.layers.signature)}。可选择Practice或Supported起点，方法契约和验收标准完全一致。使用提示不扣分。</p></div>`; }
function commonMatrix(l,fold=false) { return `<table class="trace tier-matrix"><thead><tr><th>类别</th><th>前置状态</th><th>操作</th><th>统一预期</th></tr></thead><tbody>${l.layers.checks.map(r=>`<tr>${r.map((v,n)=>`<td>${fold&&n===3?`<details><summary>核对预期</summary><p>${esc(v)}</p></details>`:esc(v)}</td>`).join('')}</tr>`).join('')}</tbody></table>`; }
function supportPanel(l,withCode=false) {const t=l.layers;return `<details class="support-panel"><summary>需要支持时展开：仍完成同一个核心任务</summary><p>按需取用以下提示。可以随时回到自主实现，不固定分组，也不因使用提示扣分。</p><ol class="support-steps">${t.supportSteps.map(s=>`<li>${esc(s)}</li>`).join('')}</ol>${t.hints.map((v,n)=>`<details><summary>提示${n+1}：${esc(v[0])}</summary><p>${esc(v[1])}</p></details>`).join('')}${withCode?`<details><summary>查看带提示的完整类骨架 ${t.supportedFile}</summary>${sourceViewer(l,t.supportedFile,'同一核心契约；有提示的起点')}</details>`:''}<p class="sub">验收自己的提示骨架：java ${t.supportedChecksFile.replace('.java','')}。它与CoreChecks使用同一组断言。</p></details>`; }
function gateStatus(l) { return coreGateComplete(l)?'共同核心证据已记录并标记人工核验，可以进入深度挑战。':'先完成共同核心及三类验收，再由同伴或教师核验；无需靠额外题量换取进入资格。'; }
function challengePanel(l) {const t=l.layers;return `<section class="deep-section"><p class="eyebrow">深度挑战 · 在同一项目上深化</p><h3>${esc(t.challenge)}</h3><p class="gate-status" data-gate-status="${l.id}">${esc(gateStatus(l))}</p><button class="primary" data-start-deep="${l.id}" ${coreGateComplete(l)?'':'disabled'}>进入深度挑战</button><p class="sub">所有人可预览要求；开始实现前先在第16页完成共同核心的证据核验。挑战不替换核心、不以新增无关功能或重复题量计分。</p><details data-deep="${l.id}" ${store.get('tier-deep-v1-'+l.id)==='1'?'open':''}><summary>预览挑战任务、约束与完成标准</summary><ol class="support-steps">${t.challengeSteps.map(v=>`<li>${esc(v)}</li>`).join('')}</ol><table class="trace"><thead><tr><th>挑战场景</th><th>需提供的证据</th></tr></thead><tbody>${t.challengeChecks.map(r=>`<tr><td>${esc(r[0])}</td><td>${esc(r[1])}</td></tr>`).join('')}</tbody></table><details><summary>打开同项目挑战工作区 ${t.challengeFile}</summary>${sourceViewer(l,t.challengeFile,'核心通过后，保留原验收并完成设计TODO')}</details><p class="sub">运行Challenge前会再次执行自己的CoreChecks；使用Supported起点时运行：java ${t.challengeFile.replace('.java','')} supported。</p>${workBox(l,'tier-challenge-v1','记录设计选择、反例、核心回归结果，以及挑战验证证据…')}</details></section>`; }
function gatePanel(l){return `<section class="core-gate"><h3>核心验收记录</h3><p class="sub">这是本机自检与人工核验记录，不会在浏览器中编译Java，也不会自动认定能力水平。</p>${l.layers.gate.map((s,n)=>`<label class="task-check"><input type="checkbox" data-core-gate="${l.id}-${n}" ${store.get(gateKey(l,n))==='1'?'checked':''}><span>${esc(s)}</span></label>`).join('')}<p class="gate-status" data-gate-status="${l.id}">${esc(gateStatus(l))}</p>${l.id>=3?'':`<button class="primary" data-start-deep="${l.id}" ${coreGateComplete(l)?'':'disabled'}>核心核验完成，进入深度挑战</button>`}</section>`;}
function tierAssessment(){return `<div class="assessment"><h3>共同目标优先的评价</h3><p>共同核心功能60分，边界/失败验证与设计解释30分，深度挑战质量10分。核心完成且质量优秀即可获得90分；使用支架不扣分，未做挑战不扣核心质量分。</p></div>`;}
function layeredPage(l,p) {
 const t=l.layers,a=l.advanced;
 if(p===0)return `<p class="eyebrow">同一项目 · 共同核心任务 · 不同完成深度</p><h1>${esc(l.title)}</h1><p class="lead">${esc(l.mission)}</p>${commonBrief(l)}<ol class="list-clean">${t.core.map(v=>`<li>${esc(v)}</li>`).join('')}</ol><table class="trace"><thead><tr><th>任务推进</th><th>做什么</th></tr></thead><tbody><tr><td>共同学习</td><td>阅读同一项目、完整类与核心规则</td></tr><tr><td>按需支架</td><td>取用步骤、提示或Supported骨架，仍完成同一核心</td></tr><tr><td>深度挑战</td><td>核心核验后，比较设计、增加约束、证明反例与回归</td></tr></tbody></table><p class="sub">90分钟建议：旧程序复现8分钟、迁移练习12分钟、新知识讲解15分钟、共同核心实现30分钟、互测15分钟、检测10分钟。各页按课堂需要选用，第11页基础观察可选。</p>${projectLinks(l)}`;
 if(p===9)return `<p class="eyebrow">共同核心实现 · 按需取用支架</p><h1>同一方法，两种起点</h1>${commonBrief(l)}<p class="lead">自主实现使用${esc(a.practiceFile)}；需要支持时展开下方步骤或${esc(t.supportedFile)}。任选一个起点交付即可，验收要求相同。</p>${sourceViewer(l,a.practiceFile,'共同核心方法；自主起点')}${supportPanel(l,true)}${workBox(l,'tier-implementation-v1','记录算法、前置条件、返回契约与三类验收数据；可说明使用了哪些提示…')}<div class="focus">验证自己的实现：java CoreChecks${String(l.id).padStart(2,'0')}，或java SupportedChecks${String(l.id).padStart(2,'0')}。两者只有被测类名不同，断言完全相同。</div><details><summary>提交后核对：教师参考实现与结果</summary>${sourceViewer(l,a.solutionFile,'教师参考；不能替代自己的核心证据')}<pre class="output">${esc(a.solutionOutput)}</pre><details><summary>教师参考统一验收结果</summary><pre class="output">${esc(t.referenceCheckOutput)}</pre></details></details><p class="sub">Practice与Supported均含TODO，完成前会抛UnsupportedOperationException；完整类与main保留，避免失去代码上下文。</p>`;
 if(p===11)return `<p class="eyebrow">共同实验 · 同一方法与同一证据</p><h1>共同核心的三类验证</h1>${commonBrief(l)}<p class="lead">任选自己的Practice或Supported实现，使用下表完全相同的数据。先记录实际结果，再展开预期；不要把教师Solution的通过截图当作自己的验收。</p>${commonMatrix(l,true)}${workBox(l,'tier-experiment-v1','分别记录正常、边界、失败或状态保护用例的实际返回值与前后状态…')}${supportPanel(l,false)}<p class="sub">自动检查有助于发现规则错误；仍需解释代码并提交真实运行证据。第12课还需提交新增4条用例与故障注入记录。</p>`;
 if(p===14)return `<p class="eyebrow">同题分层任务单 · 可以动态取用提示</p><h1>共同核心与完成深度</h1>${commonBrief(l)}${t.core.map((v,n)=>`<label class="task-check"><input type="checkbox" data-task="tier-${l.id}-${n}" ${store.get('task-tier-'+l.id+'-'+n)==='1'?'checked':''}><span>${n+1}. ${esc(v)}</span></label>`).join('')}${supportPanel(l,false)}<div class="focus">共同交付：${esc(t.deliverables.join('；'))}。完成后到第16页核验；暂未通过时返回提示或故障分析，不更换为另一个简化项目。</div>${challengePanel(l)}${tierAssessment()}`;
 if(p===15)return `<p class="eyebrow">统一核心验收 · 核验后再深化</p><h1>共同验收与进入条件</h1>${commonMatrix(l)}${workBox(l,'tier-accept-v1','记录三类实际结果、失败修复与口头解释要点；请同伴或教师核验…')}<p class="sub">运行CoreChecks验Practice，运行SupportedChecks验Supported。ReferenceChecks只验证教师Solution。第12课自动检查不代替故障注入和新增用例的人工证据。</p>${gatePanel(l)}${tierAssessment()}`;
 return null;
}
function refreshGateStatus(l){document.querySelectorAll('[data-gate-status="'+l.id+'"]').forEach(n=>n.textContent=gateStatus(l));document.querySelectorAll('[data-start-deep="'+l.id+'"]').forEach(n=>n.disabled=!coreGateComplete(l));}
document.addEventListener('change',e=>{if(!e.target.dataset.coreGate)return;const [id,n]=e.target.dataset.coreGate.split('-');const l=COURSE[Number(id)-1];store.set(gateKey(l,n),e.target.checked?'1':'0');refreshGateStatus(l);});
document.addEventListener('click',e=>{const b=e.target.closest('[data-start-deep]');if(!b)return;const l=COURSE[Number(b.dataset.startDeep)-1];if(!coreGateComplete(l))return;store.set('tier-deep-v1-'+l.id,'1');if(page!==14&&!reading){go(l.id-1,14);return}const panel=document.querySelector('[data-deep="'+l.id+'"]');if(panel){if(lesson01Wide()&&isRightLessonDetail(panel))expandRightLessonDetail(panel);else{panel.open=true;panel.scrollIntoView({behavior:'smooth',block:'start'});}}});

function guiAsset(name){const key=name.replace(/\.(png|jpg)$/,'');return typeof EMBED_IMAGES==='object'&&EMBED_IMAGES[key]?EMBED_IMAGES[key]:'assets/'+name;}
function guiPicture(l){return `<figure class="gui-picture"><img class="gui-shot" src="${guiAsset(l.gui.image)}" alt="第${l.id}课真实Java Swing应用内容区"><figcaption>实际Java Swing组件渲染截图。第${l.id}课按阶段开放功能；窗口应用可独立编译运行。<a download="${l.gui.image}" href="${guiAsset(l.gui.image)}">下载原尺寸图</a></figcaption></figure>`;}
function guiPage(l,p){
 if(!l.gui)return null;
 if(p===1)return `<p class="eyebrow">本课组件、数据与执行线程</p><h1>从窗口到业务对象</h1><p class="lead">本课主读下面几个完整类，其余UI与异步支持骨架随项目提供。课堂逐步实现功能，源码不拆成脱离类体的零散片段。</p><table class="trace"><thead><tr><th>完整文件</th><th>职责</th></tr></thead><tbody>${l.gui.focusFiles.map(n=>`<tr><td>${n}</td><td>${esc(roleFor(n))}</td></tr>`).join('')}</tbody></table><div class="focus">GUI调用链：main安排EDT创建窗口，事件监听读取输入，Service执行规则，TableModel更新列表。IO与HTTP先使用预置后台骨架，第10–11课实现并验证线程机制。</div><p>${esc(l.gui.capabilities)}</p>${projectLinks(l)}`;
 if(p===5){const shotHtml=guiPicture(l);const contentHtml=`<p class="lead">${esc(l.layers.contract)}</p>${projectLinks(l)}<p><a download="特工训练营_图形管理系统.zip" href="${fileHref('应用程序/特工训练营_图形管理系统.zip')}">下载结课桌面应用（源码、JAR、启动说明）</a></p><pre class="output">javac -encoding UTF-8 *.java\njava CampApp\n\n完成自己的方法后：java Practice${String(l.id).padStart(2,'0')} 或 java Supported${String(l.id).padStart(2,'0')}</pre>${sourceViewer(l,'CampApp.java','class CampApp > main > launch > SwingUtilities.invokeLater')}<p class="sub">终端用于编译、启动和开发验收；业务结果显示在实际窗口的列表、表单、提示、任务下拉框和进度条。HTML预览不代替Java程序。</p>`;if(l.id>=6){return `<p class="eyebrow">真正运行的Java桌面应用</p><h1>本课图形化成果</h1><div class="goal-split goal-split-wide"><div class="goal-shot">${shotHtml}</div><div class="goal-text">${contentHtml}</div></div>`;}return `<p class="eyebrow">真正运行的Java桌面应用</p><h1>本课图形化成果</h1>${shotHtml}${contentHtml}`;}
 if(p===10)return `<p class="eyebrow">读懂界面与事件，再回到Java实现</p><h1>档案界面交互预览</h1><p class="sub">此处用浏览器演示查询、表格选择与编辑。文件IO、HTTP与多线程需运行本课Java项目；它们已在真实Swing应用中接入。</p><div id="gui-lab" class="gui-lab" aria-live="polite"></div><div class="focus">在Java窗口复现同样操作，沿CampFrame事件监听追到本课核心方法，记录界面与业务对象的前后状态。</div>`;
 return null;
}
let guiLabState=null;
function renderGuiLab(){
 if(!guiLabState||guiLabState.lesson!==current){guiLabState={lesson:current,next:4,selected:null,key:'',filter:'全部',message:'点击一行回填表单。',rows:[{id:1,name:'猎鹰',contact:'A-001',note:'观察与协作',status:'待训练'},{id:2,name:'夜莺',contact:'A-002',note:'完成入营考核',status:'已完成'},{id:3,name:'灰狼',contact:'A-003',note:'补充协同训练',status:'待训练'}]};}
 const s=guiLabState;const rows=s.rows.filter(r=>(s.filter==='全部'||r.status===s.filter)&&(!s.key||r.name.includes(s.key)||r.contact.toLowerCase().includes(s.key.toLowerCase())));const selected=s.draft||s.rows.find(r=>r.id===s.selected)||{name:'',contact:'',note:'',status:'待训练'};
 $('#gui-lab').innerHTML=`<div class="gui-lab-title">特工训练营 · 档案管理预览</div><fieldset><legend>特工查询</legend><select id="gui-filter" aria-label="状态筛选">${['全部','待训练','已完成'].map(v=>`<option ${s.filter===v?'selected':''}>${v}</option>`).join('')}</select><input id="gui-key" placeholder="代号或联络标识" value="${esc(s.key)}" aria-label="查询关键词"><button data-gui-action="query">查询</button><button data-gui-action="reset">重置查询</button></fieldset><fieldset><legend>特工列表</legend><div class="gui-table-scroll"><table><thead><tr><th>编号</th><th>特工代号</th><th>联络标识</th><th>状态</th><th>备注信息</th></tr></thead><tbody>${rows.map(r=>`<tr class="${r.id===s.selected?'chosen':''}"><td>${r.id}</td><td><button data-gui-row="${r.id}">${esc(r.name)}</button></td><td>${esc(r.contact)}</td><td>${r.status}</td><td>${esc(r.note)}</td></tr>`).join('')||'<tr><td colspan="5">没有匹配档案</td></tr>'}</tbody></table></div></fieldset><fieldset><legend>档案添加 / 修改</legend><div class="gui-edit-grid"><label>代号<input id="gui-name" value="${esc(selected.name)}"></label><label>联络标识<input id="gui-contact" value="${esc(selected.contact)}"></label><label>备注<input id="gui-note" value="${esc(selected.note)}"></label><label>状态<select id="gui-status">${['待训练','已完成'].map(v=>`<option ${selected.status===v?'selected':''}>${v}</option>`).join('')}</select></label></div><div class="gui-lab-actions"><button data-gui-action="add">添加</button><button data-gui-action="update">修改所选</button><button data-gui-action="delete">删除所选</button><button data-gui-action="clear">清空表单</button></div></fieldset><p class="gui-lab-message">${esc(s.message)} 当前${rows.length}条 / 总计${s.rows.length}条</p>`;
}
document.addEventListener('click',e=>{const row=e.target.closest('[data-gui-row]');if(row){guiLabState.selected=Number(row.dataset.guiRow);guiLabState.draft=null;guiLabState.message='已按编号'+guiLabState.selected+'回填。';renderGuiLab();return}const b=e.target.closest('[data-gui-action]');if(!b)return;const s=guiLabState,action=b.dataset.guiAction;try{
 if(action==='query'){s.key=$('#gui-key').value.trim();s.filter=$('#gui-filter').value;}
 else if(action==='reset'){s.key='';s.filter='全部';}
 else if(action==='clear'){s.selected=null;s.draft=null;}
 else if(action==='delete'){if(s.selected==null)throw Error('请先选择一行');s.rows=s.rows.filter(r=>r.id!==s.selected);s.selected=null;s.draft=null;s.message='删除成功。';}
 else {const name=$('#gui-name').value.trim();if(!name)throw Error('代号必填，未修改档案');const p={name,contact:$('#gui-contact').value,note:$('#gui-note').value,status:$('#gui-status').value};if(action==='add'){p.id=s.next++;s.rows.push(p);s.selected=p.id;s.draft=null;s.message='添加成功。';}else{const i=s.rows.findIndex(r=>r.id===s.selected);if(i<0)throw Error('请先选择一行');p.id=s.selected;s.rows[i]=p;s.draft=null;s.message='修改成功，编号未改变。';}}
 }catch(ex){s.message=ex.message}renderGuiLab();});

document.addEventListener('click',async e=>{const b=e.target.closest('[data-lesson],[data-prep],[data-go],[data-answer],[data-copy]');if(!b)return;if(b.dataset.prep)location.hash='prep='+b.dataset.prep;if(b.hasAttribute('data-lesson'))go(Number(b.dataset.lesson));if(b.dataset.go){const[i,p]=b.dataset.go.split(',').map(Number);go(i,p)}if(b.hasAttribute('data-answer')){const n=Number(b.dataset.answer),l=COURSE[current];document.querySelectorAll('[data-answer]').forEach(x=>x.classList.remove('correct','wrong'));b.classList.add(n===l.correct?'correct':'wrong');$('#quizFeedback').textContent=(n===l.correct?'回答正确。':'再想一想。')+l.explain}if(b.dataset.copy){try{await navigator.clipboard.writeText(COURSE[current].code);b.textContent='已复制'}catch{b.textContent='请选中代码复制'}}});
document.addEventListener('change',e=>{if(e.target.dataset.task)store.set('task-'+e.target.dataset.task,e.target.checked?'1':'0')});document.addEventListener('input',e=>{if(e.target.dataset.work)store.set('work-'+e.target.dataset.work,e.target.value);if(e.target.id==='exitAnswer')store.set('exit-v3-'+COURSE[current].id,e.target.value)});
$('#search').addEventListener('input',e=>nav(e.target.value));$('#prev').onclick=()=>{if(current<0)return;if(page>0)go(current,page-1);else if(current>0)go(current-1,stages.length-1);else location.hash='home'};$('#next').onclick=()=>{if(current<0)location.hash='prep=1';else if(page<stages.length-1)go(current,page+1);else if(current<COURSE.length-1)go(current+1)};$('#menuToggle').onclick=()=>document.body.classList.toggle('no-sidebar');$('#readMode').onclick=()=>{if(current<0)return;reading=!reading;render()};$('#full').onclick=()=>{if(document.fullscreenElement)document.exitFullscreen();else document.documentElement.requestFullscreen?.().catch(()=>{})};$('#notesToggle').onclick=()=>{const l=COURSE[current];if(l?.beginner){$('#noteContent').innerHTML=beginnerNotes(l,page);$('#noteDialog').showModal();applyCourseFont();return;}$('#noteContent').innerHTML=l?`<p><b>共同交付：</b>${esc(l.layers.title)}</p><p>${esc(l.layers.contract)}</p>${l.layers.guide.map(v=>`<p>${esc(v)}</p>`).join('')}<p><b>课堂安排：</b>旧程序复现8分钟、迁移练习12分钟、新知识讲解15分钟、共同核心实现30分钟、互测15分钟、检测10分钟。先巡视尚未通过核心的学生；已通过者用自己的挑战工作区，不长期担任助教。</p><p><b>进阶门槛：</b>正常、边界、失败/状态保护三类证据通过，能解释类位置、参数、返回值与状态变化，并由同伴或教师核验。页面勾选是人工记录，不自动运行Java。</p><p><b>评价：</b>共同核心60分，验证与设计解释30分，挑战10分。使用提示不扣分，未做挑战不扣核心质量分。</p><p><b>文件选择：</b>Practice与Supported任选其一，分别运行CoreChecks或SupportedChecks，断言完全相同。ReferenceChecks只验教师Solution。Challenge先复验核心再进入深度TODO。</p>`:'<p>每课同一项目、共同核心、不同完成深度。可随时取用支架，不固定给学生贴水平标签。选择课次后查看专属巡视与深化问题。</p>';$('#noteDialog').showModal();applyCourseFont()};$('#closeNotes').onclick=()=>$('#noteDialog').close();$('#print').onclick=()=>{if(current<0)return;const old=reading;reading=true;render();window.print();reading=old;render()};document.addEventListener('keydown',e=>{if(/INPUT|TEXTAREA|SELECT/.test(e.target.tagName)||$('#noteDialog').open||document.querySelector('#lesson01-extra')?.open||document.querySelector('#call-flow-dialog')?.open)return;if(e.key==='ArrowRight'||e.key==='PageDown'){e.preventDefault();$('#next').click()}if(e.key==='ArrowLeft'||e.key==='PageUp'){e.preventDefault();$('#prev').click()}if(e.key==='Home'){e.preventDefault();location.hash='home'}});window.addEventListener('hashchange',route);route();

document.addEventListener('change',e=>{if(!e.target.matches('[data-source-select]'))return;const frame=e.target.closest('.code-frame');const l=COURSE[Number(frame.dataset.lessonSource)-1];frame.innerHTML=sourceInner(l,e.target.value,'完整文件，依其class边界阅读',Number(frame.dataset.stage));applyCourseFont();if(l.beginner)prepareLesson01Code(frame);});
document.addEventListener('click',async e=>{const b=e.target.closest('[data-copy-file]');if(!b)return;const frame=b.closest('.code-frame'),l=COURSE[Number(frame.dataset.lessonSource)-1];try{const shown=frame.querySelector('[data-source-answer]')?.dataset.answerOpen==='true';await navigator.clipboard.writeText(shown?l.beginner.todoSolutions[b.dataset.copyFile].code:sourceFile(l,b.dataset.copyFile).code);b.textContent='已复制完整文件'}catch{b.textContent='请选中完整代码复制'}});

document.addEventListener('input',e=>{if(!guiLabState||!['gui-name','gui-contact','gui-note'].includes(e.target.id))return;guiLabState.draft={name:$('#gui-name').value,contact:$('#gui-contact').value,note:$('#gui-note').value,status:$('#gui-status').value};});
document.addEventListener('change',e=>{if(e.target.id==='gui-status'&&guiLabState)guiLabState.draft={name:$('#gui-name').value,contact:$('#gui-contact').value,note:$('#gui-note').value,status:$('#gui-status').value};});

function bridgeLinks(l){const t=l.transition;if(!t)return '';return `<p class="bridge-download"><a download="第${String(l.id).padStart(2,'0')}课_迁移练习.zip" href="${fileHref(t.zip)}">先下载：本课迁移练习 ZIP</a> · 独立编译，勿与其他课源码混放</p>`;}
function transitionPage(l,p){
 const t=l.transition;if(!t)return null;
 const run=`javac -encoding UTF-8 *.java\njava ${t.entry}`;
 if(p===1)return `<p class="eyebrow">从已知走向未知 / 每次只增加一个连接环节</p><h1>${esc(t.title)}</h1><table class="trace"><thead><tr><th>边界</th><th>本课约定</th></tr></thead><tbody><tr><td>保持不变</td><td>${esc(t.keep)}</td></tr><tr><td>本次改变</td><td>${esc(t.change)}</td></tr><tr><td>暂不要求</td><td>${esc(t.scope)}</td></tr></tbody></table><h3>旧经验怎样接到新代码</h3><table class="trace"><thead><tr><th>已有经验 / 原入口</th><th>新的连接 / 新增知识</th></tr></thead><tbody>${t.mapping.map(r=>`<tr>${r.map(v=>`<td>${esc(v)}</td>`).join('')}</tr>`).join('')}</tbody></table><div class="focus">先运行 ${esc(t.entry)}，讲清参数从哪里来、由哪个对象处理、结果显示在哪里，再进入本课共同核心任务。原Agent的HP仍表示血量；新管理档案的progress表示训练进度，两者不是字段改名关系。</div>${bridgeLinks(l)}<pre class="output">${esc(run)}</pre>`;
 if(p===3)return `<p class="eyebrow">迁移对照 / 完整文件与调用关系</p><h1>先跑旧入口，再改一个环节</h1><p class="lead">${esc(t.change)}。先标注“输入 → 业务规则 → 输出”，再对比下列完整类；依赖文件可在选择器中打开，不需要从完整管理窗口反推。</p><h3>迁移前：${esc(t.before)}</h3>${sourceViewer(l,t.before,'迁移前入口或独立验证；完整类')}<h3>迁移后：${esc(t.after)}</h3>${sourceViewer(l,t.after,'迁移后的连接或实现；完整类')}<h3>课堂逐步操作</h3><ol class="list-clean">${t.steps.map(v=>`<li>${esc(v)}</li>`).join('')}</ol>${workBox(l,'bridge-compare','写出保留的业务调用、新增的连接代码，以及本次没有改动的规则…')}${bridgeLinks(l)}`;
 if(p===7)return `<p class="eyebrow">迁移验收 / 同样输入，核对规则与界面</p><h1>证明只是迁移，没有偷偷改规则</h1><p class="lead">${esc(t.expected)}</p>${l.id<=6?`<table class="trace"><thead><tr><th>复现条件</th><th>统一业务预期</th><th>界面证据</th></tr></thead><tbody><tr><td>猎鹰100HP/攻击20，对手61HP/攻击10</td><td>4回合，实际伤害61，猎鹰剩70HP</td><td>窗口显示与ConsoleBaseline相同结果</td></tr><tr><td>受伤后治疗，或死亡后治疗</td><td>不超过100；死亡不能被普通治疗复活</td><td>同一个Agent跨按钮事件保留状态</td></tr><tr><td>选择、排序或编辑备注</td><td>只改变选中ID；备注不改变HP</td><td>第4–6步复验目标行与其他行</td></tr></tbody></table><p class="sub">第1–2步先验一次完整对战；第3步加入多次事件与治疗；第4–6步再验选行与备注。每步只验已经开放的功能。</p>`:`<div class="focus">本课涉及新增能力，不把它伪装成旧代码的简单替换。先在无窗口探针中验证数据和失败契约，再在真实GUI中复现；模型探针不能替代按钮、文件选择与后台响应验证。</div>`}${t.probeOutput?`<details><summary>独立探针实际运行结果</summary><pre class="output">${esc(t.probeOutput)}</pre></details>`:''}<ol class="list-clean">${t.steps.map(v=>`<li>${esc(v)}</li>`).join('')}</ol>${workBox(l,'bridge-evidence','记录旧/新入口、相同输入、实际结果与保留的不变量；再写本课新增知识…')}${bridgeLinks(l)}<p>迁移验证通过后继续完成第10–16页共同核心。高水平同学可快速提交等价证据，深化排序、异常或并发反例；取用提示不扣分。</p>`;
 if(p===5&&l.id<=6)return `<p class="eyebrow">本步只看小窗口 / 后续再长出完整系统</p><h1>${esc(t.title)}</h1><figure class="gui-picture bridge-picture"><img class="gui-shot" src="${guiAsset(t.image)}" alt="第${l.id}步真实Java迁移小窗口"><figcaption>实际Swing程序截图。本步入口：${esc(t.entry)}；业务仍使用原Agent与BattleService。</figcaption></figure><p class="lead">${esc(t.keep)}</p>${bridgeLinks(l)}<pre class="output">${esc(run)}</pre>${sourceViewer(l,t.entry+'.java','本步窗口入口；依赖沿选择器追踪')}<details><summary>后续目标预览：完整管理系统与本课共同核心</summary><p>先完成上面的小窗口迁移，再进入同题分层任务。此处完整框架是后续成果参照，不要求此刻读懂全部文件。</p>${guiPicture(l)}<p>${esc(l.layers.contract)}</p>${projectLinks(l)}</details>`;
 return null;
}

function prepNav(query=''){return [{id:1,title:'认识与创建窗口',words:'基础 JFrame JLabel setTitle setSize add 方法调用'},{id:2,title:'按钮与窗口操作',words:'基础 JButton JTextField setText getText 事件 清空'}].filter(l=>(l.title+l.words).toLowerCase().includes(query)).map(l=>`<button data-prep="${l.id}" class="${location.hash==='#prep='+l.id?'active':''}"><span class="num">预${l.id}</span><span>${l.title}<small>新增预备课 · 45分钟 / 18页</small></span></button>`).join('');}
function prepView(id){document.body.classList.remove('lesson01-present');current=-1;reading=false;document.body.classList.add('prep-mode');document.body.classList.remove('reading');nav($('#search').value);const name=id===1?'预备第1课_认识与创建窗口.html':'预备第2课_按钮与窗口操作.html';$('#breadcrumb').textContent='GUI预备第'+id+'课 / 职高高三';$('#main').innerHTML=`<div class="prep-top"><span>先完成预备1，再学预备2，随后进入原第1课。</span><a download="${name}" href="${fileHref('GUI预备课/'+name)}">下载独立HTML课件</a><a href="#lesson=1&page=1">原第1课 →</a></div><iframe id="prep-frame" title="GUI预备第${id}课独立教学课件" src="${fileHref('GUI预备课/'+name)}"></iframe>`;window.scrollTo(0,0);}
window.addEventListener('message',e=>{const f=document.querySelector('#prep-frame');if(f&&e.source===f.contentWindow&&e.data?.type==='prep-enter-main')go(0,0);});

function gateKey(l,n){return (l.beginner?'simple01-'+l.beginner.version:'tier-gate-v1')+'-'+l.id+'-'+n;}
function beginnerNotes(l,p){const b=l.beginner.pages[p];return `<p><b>本页：</b>${esc(b.title)} · 建议${b.minutes}分钟（本课共${l.beginner.minutes||90}分钟）</p><p><b>如何讲：</b>${esc(b.note)}</p><p><b>追问：</b>${esc(b.ask)}</p><p><b>先修与新增：</b>${esc(l.beginner.prior||'学生原Agent与预备1、2')}；${esc(l.beginner.new||'把对象方法接到标签')}。</p><p><b>本课主读：</b>${esc(l.beginner.coreFiles.join('、'))}。${esc(l.beginner.scope||'固定窗口与监听模板延用，不先读管理框架。')}</p><p><b>同题分层：</b>Practice或Supported任选一个；核心60分、验证解释30分、同一项目深化10分，提示不扣分。真实操作核验不能由教师参考或浏览器演示代替。</p>`;}
function beginnerDownload(l){const nn=String(l.id).padStart(2,'0');return `<p class="project-download"><a download="第${nn}课_GUI项目.zip" href="${fileHref(l.project.zip)}">下载第${nn}课Java项目（上课对照、练习与提示）</a></p><p class="sub">本课主读：${esc(l.beginner.coreFiles.join('、'))}。其余文件是旧功能、对照或练习版本，不要求全部从零编写。</p>`;}
function beginnerDeep(l,stageIndex=page){if(l.beginner.exercises)return todoLessonDeep(l);const id=l.id;return `<section class="deep-section"><p class="eyebrow">同一项目 · 核心核验后深化</p><h3>${esc(l.layers.challenge)}</h3><p data-gate-status="${id}" class="gate-status">${esc(gateStatus(l))}</p><button data-start-deep="${id}" class="primary" ${coreGateComplete(l)?'':'disabled'}>核心核验后进入深化</button><details data-deep="${id}" ${store.get('tier-deep-v1-'+id)==='1'&&coreGateComplete(l)?'open':''}><summary>预览同一项目的深化任务</summary><p>${esc(l.beginner.deepText||'在原窗口增加0HP提示，保留全部共同验收。')}</p><p>先写正常、边界、失败与旧功能回归条件，再在本课工作区实现；不靠新增无关功能替代核心。</p>${sourceViewer(l,l.layers.challengeFile,'保留共同核心，完成同一项目深化TODO',stageIndex)}</details></section>`;}
function gameLessonCard(l,p){
    if(!l.game || l.gamePages || ![5,15].includes(p)) return '';
    const g=l.game, title=p===5?'本课游戏调用':'游戏联动验收';
    const codeBlock=p===5?`<pre class="output"><code>${esc(g.code)}</code></pre>`:'';
    const screenshot=({8:'lesson-refresh/l08-normal.png',9:'game-09-map.png',22:'game-22-progress.png'})[l.id];
    const preview=p===5&&screenshot?`<details><summary>查看 Swing 游戏组件</summary><img style="max-width:100%;height:auto" src="${guiAsset(screenshot)}" alt="${esc(g.title)}的 Swing 组件"></details>`:'';
    return `<section class="focus game-lesson"><h3>${title} · ${esc(g.title)}</h3>${codeBlock}<p>${esc(g.check)}</p>${preview}<p><a download href="${fileHref(l.project.zip)}">下载本课含游戏框架的 Java 项目</a></p></section>`;
}
function callFlowButton(l){
 return `<button type="button" class="call-flow-button" data-open-call-flow="${l.id}" aria-haspopup="dialog">函数调用逻辑</button>`;
}

function showCallFlow(l){
 if(!l?.callFlow)return;
 const dialog=document.createElement('dialog');
 dialog.id='call-flow-dialog';
 dialog.className='call-flow-dialog';
 dialog.setAttribute('aria-labelledby','call-flow-title');
 const methods=[];
 function drawTree(nodes){
  return `<ol class="call-flow-tree">${nodes.map(item=>{
   const index=item.site?methods.push(item)-1:null;
   const title=item.site
    ?`<button type="button" data-flow-method="${index}" aria-pressed="false"><code>${esc(item.name)}</code><span>${esc(item.site.file)} · ${item.site.start} 行</span></button>`
    :`<strong>${esc(item.name)}</strong>`;
   return `<li>${item.edge?`<div class="call-flow-edge">${esc(item.edge)}</div>`:''}<div class="call-flow-node${item.mark?' is-highlighted':''}">${title}${item.mark?'<span class="call-flow-mark">本页高亮</span>':''}<p>${esc(item.description)}</p></div>${item.children.length?drawTree(item.children):''}</li>`;
  }).join('')}</ol>`;
 }
 dialog.innerHTML=`<div class="call-flow-header"><div><h2 id="call-flow-title">函数调用逻辑</h2><p>第 ${String(l.id).padStart(2,'0')} 课 · ${esc(l.title)}</p></div>
 <form method="dialog"><button type="submit" autofocus aria-label="关闭函数调用逻辑">关闭</button></form></div>
 <div class="call-flow-body"><section class="call-flow-graph" aria-label="调用关系图"><p class="call-flow-guide">沿连线查看调用和分支。点带文件名的节点可查看本课参考版源码。</p>${drawTree(l.callFlow)}</section>
 <section class="call-flow-source" aria-label="函数源码"></section></div>`;
 const source=dialog.querySelector('.call-flow-source');
 function showMethod(index, scrollToSource=false){
  const item=methods[index];
  if(!item)return;
  const {file,start,end,marks}=item.site;
  const lines=sourceFile(l,file).code.split('\n').slice(start-1,end);
  dialog.querySelector('[aria-pressed="true"]')?.setAttribute('aria-pressed','false');
  dialog.querySelector(`[data-flow-method="${index}"]`)?.setAttribute('aria-pressed','true');
  source.innerHTML=`<div class="call-flow-source-head"><h3>${esc(item.name)}</h3>
   <a href="${esc(sourceHref(l,file))}" download="${esc(file)}">${esc(file)} · 下载完整文件</a> <button type="button" class="call-flow-back" data-flow-back>返回调用图</button></div>
   <pre aria-label="${esc(file)} 第 ${start} 到 ${end} 行"><code>${lines.map((line,offset)=>{
    const lineNo=start+offset;
    return `<span class="call-flow-code-line${marks.includes(lineNo)?' is-highlighted':''}"><span aria-hidden="true">${lineNo}</span>${code(line)||' '}</span>`;
   }).join('')}</code></pre>`;
  source.scrollTop=0;
  scaleCourseText(source,courseFontPercent());
  if(scrollToSource&&matchMedia('(max-width:760px)').matches)source.scrollIntoView({block:'start'});
 }
 dialog.addEventListener('click',event=>{
  const button=event.target.closest('[data-flow-method]');
  if(button)showMethod(Number(button.dataset.flowMethod),true);
  if(event.target.closest('[data-flow-back]')){
   const active=dialog.querySelector('[data-flow-method][aria-pressed="true"]');
   active?.scrollIntoView({block:'center'});
   active?.focus({preventScroll:true});
  }
 });
 dialog.addEventListener('close',()=>dialog.remove(),{once:true});
 document.body.append(dialog);
 dialog.showModal();
 scaleCourseText(dialog,courseFontPercent());
 showMethod(methods.findIndex(item=>item.mark));
}

document.addEventListener('click',event=>{
 const button=event.target.closest('[data-open-call-flow]');
 if(button)showCallFlow(COURSE[Number(button.dataset.openCallFlow)-1]);
});

function gamePageEvidence(l,p){
    const item=l.gamePages?.[p];
    if(!item)return '';
    const source=sourceHref(l,item.file);
    const image=guiAsset(item.image);
    const flow=p===4&&l.callFlow?callFlowButton(l):'';
    const proof=`<details><summary>查看本页 Swing 截图</summary><figure class="gui-picture course-proof"><img src="${image}" alt="${esc(item.caption)}"><figcaption>${esc(item.caption)}</figcaption></figure></details>`;
    return `<section class="focus game-lesson page-evidence" data-game-page="${p+1}"><h3>本页操作与源码</h3><p>${esc(item.task)}</p>
        <p><a data-game-source download="${esc(item.file)}" href="${esc(source)}">${esc(item.file)}</a> · 第 ${item.line} 行附近</p>${proof}${flow}</section>`;
}
function beginnerPage(l,p){if(l.id>=3&&p===14)return depthPracticePage(l);const b=l.beginner.pages[p];return `<p class="eyebrow">${l.id===1?'已完成预备1、2 / 只接入自己的Agent':'承接上一课 / 同一个Agent与窗口'} / 第${p+1}页 · ${b.minutes}分钟</p><h1>${esc(b.title)}</h1><div class="beginner-stage-body">`+gamePageEvidence(l,p)+b.html.replace(/\{\{source:([^|}]+)\|([^}]+)\}\}/g,(_,n,scope)=>sourceViewer(l,n,scope,p)).replace(/\{\{work:([^|}]+)\|([^}]+)\}\}/g,(_,key,ask)=>workBox(l,'simple01-'+key,ask)).replace(/\{\{image:([^}]+)\}\}/g,(_,n)=>`<figure class="gui-picture simple-agent-picture"><img class="gui-shot" src="${guiAsset(n)}" alt="第${l.id}课${esc(l.title)}实际Java窗口内容区"><figcaption>实际运行的Java Swing内容区；截图为实测时的操作状态，初始值以任务单为准。系统外框与字体可能不同。</figcaption></figure>`).replace(/\{\{exercise:(core|deep)\}\}/g,(_,kind)=>exerciseViewer(l,kind)).replace('{{download}}',beginnerDownload(l)).replace('{{console}}',`<pre class="output">${esc(l.beginner.consoleOutput)}</pre><p class="sub">a和受伤日志来自原Agent；本课不把调试输出误当成GUI反馈。</p>`).replace('{{gate}}',gatePanel(l)).replace('{{deep}}',beginnerDeep(l,p)).replace('{{quiz}}',advancedQuiz(l))+gameLessonCard(l,p)+'</div>';}
var simpleAgentHp=200,simpleAgentClicks=0;
document.addEventListener('click',e=>{const b=e.target.closest('[data-agent-simple]');if(!b)return;if(b.dataset.agentSimple==='restart'){simpleAgentHp=200;simpleAgentClicks=0;}else{simpleAgentHp=Math.max(0,Math.min(300,simpleAgentHp-50));simpleAgentClicks++;}findLesson01Element('#simple-hp').textContent='当前血量：'+simpleAgentHp;findLesson01Element('#simple-call').textContent=`HTML模拟第${simpleAgentClicks}次点击；对象hp：${simpleAgentHp}；标签文字：当前血量：${simpleAgentHp}\nJF1.takeDamage(50);\nhpLabel.setText("当前血量：" + JF1.getHp());`;});

function isRightLessonDetail(details){
 if(current<2||current>=COURSE.length)return false;
 for(let node=details;node;node=node.parentElement?.closest('details')){
  if(node.matches('details[data-deep]')||node.querySelector(':scope>summary')?.textContent.includes('按需查看同题提示起点'))return true;
 }
 return false;
}
function expandRightLessonDetail(details){
 const host=details.closest('.beginner-stage-body')||document.querySelector('.beginner-stage-body');
 if(host?._noteGroups){const index=host._noteGroups.findIndex(group=>group.some(n=>n===details||n.contains(details)));if(index>=0)showLesson01Notes(host,Math.floor(index/(host._noteColumns||1)));}
 details.open=true;
 requestAnimationFrame(()=>{details.querySelectorAll('.code-frame').forEach(prepareLesson01Code);});
}
function lesson01Wide(){return matchMedia('(min-width:1000px) and (min-height:650px)').matches&&document.body.classList.contains('lesson01-present');}
function prepareLesson01Code(frame){
 frame.querySelector('.lesson01-code-nav')?.remove();
 const pre=frame.querySelector('.source-code');if(!pre)return;
 if(!lesson01Wide()){pre.querySelectorAll('.source-line').forEach(n=>n.hidden=false);return;}
 const bar=document.createElement('div');bar.className='lesson01-code-nav';bar.innerHTML='<button data-code-prev aria-label="上一屏代码">← 代码</button><span></span><button data-code-focus>定位高亮</button><button data-code-next aria-label="下一屏代码">代码 →</button>';frame.append(bar);
 const lines=[...pre.querySelectorAll('.source-line')];lines.forEach(n=>n.hidden=false);
 const available=Math.max(45,pre.clientHeight-14);let groups=[],group=[],height=0;
 for(const line of lines){const h=line.getBoundingClientRect().height;if(group.length&&height+h>available){groups.push(group);group=[];height=0;}group.push(line);height+=h;}if(group.length)groups.push(group);
 frame._codeGroups=groups;const focused=groups.findIndex(g=>g.some(n=>n.classList.contains('changed-line')));frame._focusGroup=Math.max(0,focused);showLesson01Code(frame,frame._focusGroup);
 frame.querySelector('.source-toolbar>span').textContent=frame.matches('.exercise-frame')?lines.length+'行练习摘录 · 完整类见下载文件':lines.length+'行完整源码 · 按屏切换，无需滚动';
}
function showLesson01Code(frame,index){const groups=frame._codeGroups;if(!groups?.length)return;index=Math.max(0,Math.min(groups.length-1,index));frame.dataset.codePage=index;frame.querySelectorAll('.source-line').forEach(n=>n.hidden=true);groups[index].forEach(n=>n.hidden=false);const bar=frame.querySelector('.lesson01-code-nav');if(!bar)return;const g=groups[index];bar.querySelector('span').textContent=`${index+1}/${groups.length}屏 · 行${g[0].dataset.line}–${g[g.length-1].dataset.line}`;bar.querySelector('[data-code-prev]').disabled=index===0;bar.querySelector('[data-code-next]').disabled=index===groups.length-1;bar.querySelector('[data-code-focus]').disabled=!frame.querySelector('.changed-line');}
function lesson01SplitBlocks(nodes){const out=[];for(const node of nodes){if(node.matches?.('.deep-section,.core-gate,.agent-simple-lab')){out.push(...lesson01SplitBlocks([...node.children]));continue;}const rowLimit=courseFontPercent()>=140?1:courseFontPercent()>100?2:(innerWidth<1200&&node.querySelectorAll('thead th').length>=4?1:4);if(node.matches?.('.simple-table')&&node.querySelectorAll('tbody>tr').length>rowLimit){const rows=[...node.querySelectorAll('tbody>tr')];for(let i=0;i<rows.length;i+=rowLimit){const part=node.cloneNode(true);part.querySelector('tbody').replaceChildren(...rows.slice(i,i+rowLimit).map(n=>n.cloneNode(true)));out.push(part);}continue;}out.push(node);}return out;}
function buildLesson01Deck(host,nodes){
 const lesson=host.classList.contains('beginner-stage-body')&&page===4&&!reading?COURSE[current]:null;
 const flow=lesson?.callFlow?callFlowButton(lesson):'';
 const notesColumn=flow?`<div class="lesson01-call-column"><div class="lesson01-notes"></div><div class="lesson01-call-controls">${flow}</div></div>`:'<div class="lesson01-notes"></div>';
 host.innerHTML=`<div class="lesson01-deck${flow?' has-call-flow':''}"><div class="lesson01-primary"></div>${notesColumn}</div><div class="lesson01-note-nav"><button data-note-prev>← 上一屏讲解</button><span></span><button data-note-next>下一屏讲解 →</button></div>`;
 const primary=host.querySelector('.lesson01-primary'),notes=host.querySelector('.lesson01-notes');let feature=nodes.find(n=>n.matches?.('.code-frame'))||nodes.find(n=>n.matches?.('figure'));
 // 也查找嵌套在 goal-split 内部的 figure（不移动，只用于判断布局）
 const hasNestedFigure=!feature&&nodes.some(n=>n.querySelector?.('figure'));
 const columns=feature||hasNestedFigure?1:2,available=notes.clientHeight;
 if(feature){primary.append(feature);nodes=nodes.filter(n=>n!==feature);if(feature.matches?.('.code-frame'))prepareLesson01Code(feature);}else{primary.remove();host.querySelector('.lesson01-deck').classList.add('notes-only');}
 notes.classList.toggle('double-notes',columns===2);const blocks=lesson01SplitBlocks(nodes);let groups=[],group=[],height=0;const measure=document.createElement('div');measure.className='lesson01-note-page';notes.append(measure);
 for(const block of blocks){measure.append(block);const h=block.getBoundingClientRect().height+12;if(group.length&&height+h>available-5){groups.push(group);group=[];height=0;measure.replaceChildren(block);}group.push(block);height+=h;}if(group.length)groups.push(group);measure.remove();
 host._noteGroups=groups;host._noteColumns=columns;host._noteIndex=0;showLesson01Notes(host,0);
}
function showLesson01Notes(host,index){const groups=host._noteGroups||[],cols=host._noteColumns||1,total=Math.max(1,Math.ceil(groups.length/cols));index=Math.max(0,Math.min(total-1,index));host._noteIndex=index;const notes=host.querySelector('.lesson01-notes');notes.replaceChildren();notes.classList.toggle('double-notes',cols===2);for(let i=0;i<cols;i++){const pane=document.createElement('div');pane.className='lesson01-note-page';for(const n of groups[index*cols+i]||[])pane.append(n);notes.append(pane);}const bar=host.querySelector('.lesson01-note-nav');bar.querySelector('span').textContent=total===1?'本阶段讲解已完整展示':`本阶段讲解 ${index+1}/${total}屏 · 按钮切换，内容全部保留`;bar.querySelector('[data-note-prev]').disabled=index===0;bar.querySelector('[data-note-next]').disabled=index===total-1;if(current>=0)refreshGateStatus(COURSE[current]);}
function layoutLesson01(){
 if(!lesson01Wide())return;
 const host=document.querySelector('.beginner-stage-body');if(!host)return;if(host.classList.contains('depth-stage-body')){host.querySelectorAll('details').forEach(n=>{n.open=false;if(isRightLessonDetail(n))n.dataset.rightExpand='true';});return;}host._originalNodes=[...host.children];host.querySelectorAll('details').forEach(n=>{n.open=false;if(isRightLessonDetail(n))n.dataset.rightExpand='true';});buildLesson01Deck(host,host._originalNodes);
 // Data images normally have dimensions immediately; remeasure once loaded without changing stage.
 host.querySelectorAll('img').forEach(img=>{if(!img.complete)img.addEventListener('load',()=>{if(host.isConnected)buildLesson01Deck(host,host._originalNodes);},{once:true});});
}
function openLesson01Extra(details){
 document.querySelector('#lesson01-extra')?.remove();const dialog=document.createElement('dialog');dialog.id='lesson01-extra';dialog.className='lesson01-extra';dialog.innerHTML='<div class="lesson01-extra-head"><b></b><button data-extra-close>关闭补充阅读</button></div><div class="lesson01-extra-body"></div>';dialog.querySelector('b').textContent=details.querySelector('summary')?.textContent||'补充阅读';const copies=[...details.children].filter(n=>n.tagName!=='SUMMARY').map(n=>n.cloneNode(true));document.body.append(dialog);dialog.showModal();applyCourseFont();buildLesson01Deck(dialog.querySelector('.lesson01-extra-body'),copies);dialog.addEventListener('close',()=>dialog.remove());
}
document.addEventListener('click',e=>{const frame=e.target.closest('.code-frame');if(e.target.closest('[data-code-prev]'))showLesson01Code(frame,Number(frame.dataset.codePage)-1);if(e.target.closest('[data-code-next]'))showLesson01Code(frame,Number(frame.dataset.codePage)+1);if(e.target.closest('[data-code-focus]'))showLesson01Code(frame,frame._focusGroup);const host=e.target.closest('.beginner-stage-body,.lesson01-extra-body');if(host&&e.target.closest('[data-note-prev]'))showLesson01Notes(host,host._noteIndex-1);if(host&&e.target.closest('[data-note-next]'))showLesson01Notes(host,host._noteIndex+1);if(e.target.closest('[data-extra-close]'))document.querySelector('#lesson01-extra')?.close();const summary=e.target.closest('summary');if(summary&&lesson01Wide()&&summary.closest('#main')&&!isRightLessonDetail(summary.parentElement)){e.preventDefault();openLesson01Extra(summary.parentElement);}});
document.addEventListener('toggle',e=>{if(e.target.tagName==='DETAILS'&&e.target.open&&lesson01Wide()&&e.target.closest('#main')){if(isRightLessonDetail(e.target)){requestAnimationFrame(()=>e.target.querySelectorAll('.code-frame').forEach(prepareLesson01Code));return;}e.target.open=false;openLesson01Extra(e.target);}},true);
window.addEventListener('resize',()=>{clearTimeout(window._lesson01Resize);window._lesson01Resize=setTimeout(()=>{if(current>=0&&COURSE[current]?.beginner&&!reading){document.querySelector('#lesson01-extra')?.close();render();}},150);});
document.addEventListener('fullscreenchange',()=>{if(current>=0&&COURSE[current]?.beginner&&!reading)requestAnimationFrame(()=>render());});

document.addEventListener('click',e=>{if(!e.target.closest('[data-start-deep]')||!lesson01Wide()||(current<0||!COURSE[current]?.beginner)||!coreGateComplete(COURSE[current]))return;setTimeout(()=>{const h=document.querySelector('.beginner-stage-body');const d=h?.querySelector('details[data-deep]')||h?._noteGroups?.flat().flatMap(n=>[n,...n.querySelectorAll('details')]).find(n=>n.matches?.('details[data-deep]'));if(d&&lesson01Wide()){if(isRightLessonDetail(d))expandRightLessonDetail(d);else openLesson01Extra(d);}},70);});

function courseFontPercent(){const value=Number(store.get('course-font-percent-v1')||100);return Math.max(80,Math.min(150,Number.isFinite(value)?value:100));}
function scaleCourseText(root,percent){
 if(!root)return;const nodes=[...root.querySelectorAll('*')].filter(n=>!['IMG','SVG','PATH','IFRAME','SCRIPT','STYLE','OPTION'].includes(n.tagName)&&!n.closest('.stage-nav,.source-header,.source-toolbar,.structure-legend,.lesson01-code-nav,.lesson01-note-nav'));
 for(const n of nodes){if(n.dataset.fontOriginal===undefined){n.dataset.fontOriginal=n.style.getPropertyValue('font-size');n.dataset.fontPriority=n.style.getPropertyPriority('font-size');}if(n.dataset.fontOriginal)n.style.setProperty('font-size',n.dataset.fontOriginal,n.dataset.fontPriority);else n.style.removeProperty('font-size');}
 const sizes=nodes.map(n=>parseFloat(getComputedStyle(n).fontSize));nodes.forEach((n,i)=>{if(Number.isFinite(sizes[i]))n.style.setProperty('font-size',(sizes[i]*percent/100)+'px','important');});
}
function applyCourseFont(){const percent=courseFontPercent();scaleCourseText(document.querySelector('#main'),percent);scaleCourseText(document.querySelector('#noteContent'),percent);scaleCourseText(document.querySelector('#lesson01-extra'),percent);const minus=document.querySelector('#fontDecrease'),plus=document.querySelector('#fontIncrease');if(minus){minus.disabled=percent===80;minus.title='缩小页面字体（当前'+percent+'%）';plus.disabled=percent===150;plus.title='放大页面字体（当前'+percent+'%）';document.querySelector('#fontStatus').textContent='当前字号'+percent+'%';}document.querySelector('#prep-frame')?.contentWindow.postMessage({type:'course-font-scale',percent},'*');}
document.querySelector('#fontDecrease').addEventListener('click',()=>{store.set('course-font-percent-v1',Math.max(80,courseFontPercent()-10));if(current>=0)render();else applyCourseFont();});
document.querySelector('#fontIncrease').addEventListener('click',()=>{store.set('course-font-percent-v1',Math.min(150,courseFontPercent()+10));if(current>=0)render();else applyCourseFont();});
window.addEventListener('message',e=>{const f=document.querySelector('#prep-frame');if(f&&e.source===f.contentWindow&&e.data?.type==='course-font-ready')f.contentWindow.postMessage({type:'course-font-scale',percent:courseFontPercent()},'*');});
applyCourseFont();

function findLesson01Element(selector){const direct=document.querySelector(selector);if(direct)return direct;for(const n of document.querySelector('.beginner-stage-body')?._noteGroups?.flat()||[]){if(n.matches(selector))return n;const child=n.querySelector(selector);if(child)return child;}return null;}

document.addEventListener('click',e=>{const button=e.target.closest('[data-sequence-next],[data-sequence-reset]');if(!button)return;const id=Number(button.dataset.sequenceNext||button.dataset.sequenceReset),l=COURSE[id-1],nn=String(id).padStart(2,'0');window._sequenceSteps=window._sequenceSteps||{};const index=button.dataset.sequenceReset!==undefined?0:((window._sequenceSteps[id]??-1)+1)%l.beginner.trace.length;window._sequenceSteps[id]=index;const row=l.beginner.trace[index];findLesson01Element('#sequence-title-'+nn).textContent='第'+(index+1)+'步：'+row[1];findLesson01Element('#sequence-before-'+nn).textContent='前置状态：'+row[0];findLesson01Element('#sequence-result-'+nn).textContent='预期结果：'+row[2]+'\n（调用顺序示意，不执行Java）';});

function exerciseViewer(l,kind){const ex=l.beginner.exercises[kind];return `<section class="code-frame exercise-frame" data-exercise="${kind}" data-lesson-source="${l.id}" data-stage="14" data-answer-open="false"><div class="source-header"><div><b>${esc(ex.file)}</b><small>位置：${esc(ex.scope)}</small><small class="change-caption">${esc(ex.title)} · 默认仅展示TODO</small></div><button class="exercise-answer-button" data-exercise-answer aria-expanded="false" title="教师展示核对答案">答案</button></div><div class="source-toolbar"><span>本页为练习位置摘录；完整类与main见下载文件</span><a download="${esc(ex.file)}" href="${sourceHref(l,ex.file)}">下载完整练习文件</a></div><pre class="source-code"><code>${exerciseRows(ex,false)}</code></pre></section>`;}
function exerciseRows(ex,show){let line=0;return ex.items.map((item,index)=>`<span class="source-line changed-line exercise-todo" data-line="${++line}"><i>${index+1}</i><span>// ${esc(item.todo)}</span></span>`+(show?`<span class="source-line exercise-location" data-line="${++line}"><i></i><span>位置：${esc(item.location)}</span></span>`+item.answer.split('\n').map(answer=>`<span class="source-line exercise-solution" data-line="${++line}"><i>答</i><span>${code(answer)}</span></span>`).join(''):'' )).join('');}
function firstLessonDeep(l){return `<section class="deep-section"><p class="eyebrow">同一项目 · 核心核验后深化</p><h3>增加状态提示：血量为0显示“已倒下”，否则显示“仍可训练”</h3><p data-gate-status="1" class="gate-status">${esc(gateStatus(l))}</p><button data-start-deep="1" class="primary" ${coreGateComplete(l)?'':'disabled'}>核心核验后进入深化</button><details data-deep="1"><summary>打开深化练习</summary><p>完成状态提示TODO，保留原受伤与血量显示功能；先独立运行，再按需展示答案核对。</p>${exerciseViewer(l,'deep')}</details></section>`;}
document.addEventListener('click',e=>{const button=e.target.closest('[data-exercise-answer]');if(!button)return;const frame=button.closest('[data-exercise]'),l=COURSE[Number(frame.dataset.lessonSource)-1],show=frame.dataset.answerOpen!=='true';frame.dataset.answerOpen=String(show);button.textContent=show?'收起答案':'答案';button.setAttribute('aria-expanded',String(show));frame.querySelector('.source-code code').innerHTML=exerciseRows(l.beginner.exercises[frame.dataset.exercise],show);applyCourseFont();prepareLesson01Code(frame);});

function todoLessonDeep(l){const id=l.id,ex=l.beginner.exercises.deep,goal=ex.goal||'增加状态提示：血量为0显示“已倒下”，否则显示“仍可训练”';return `<section class="deep-section"><p class="eyebrow">同一项目 · 核心核验后深化</p><h3>${esc(goal)}</h3><p data-gate-status="${id}" class="gate-status">${esc(gateStatus(l))}</p><button data-start-deep="${id}" class="primary" ${coreGateComplete(l)?'':'disabled'}>核心核验后进入深化</button><details data-deep="${id}"><summary>打开深化练习</summary><p>完成深化TODO，保留共同核心功能；先独立运行，再按需展示答案核对。</p>${exerciseViewer(l,'deep')}</details></section>`;}

// Answer visibility belongs to this viewer only; each render starts hidden.
document.addEventListener('click',e=>{const button=e.target.closest('[data-source-answer]');if(!button)return;const frame=button.closest('.code-frame'),l=COURSE[Number(frame.dataset.lessonSource)-1],show=button.dataset.answerOpen!=='true';frame.innerHTML=sourceInner(l,button.dataset.sourceAnswer,frame.dataset.scope||'完整文件',Number(frame.dataset.stage),show);applyCourseFont();if(l.beginner)prepareLesson01Code(frame);});

function depthPracticePage(l){
 const f=l.beginner.depthFocus;
 return `<p class="eyebrow">同一项目 · 不同完成深度 / 第15页 · ${l.beginner.pages[14].minutes}分钟</p><h1>${esc(f.title)}</h1><div class="beginner-stage-body depth-stage-body"><div class="depth-workspace"><aside class="depth-brief"><p class="eyebrow">本页只增加的新要求</p><h2>在已有作品上多走一步</h2><ul>${f.rules.map(x=>`<li>${esc(x)}</li>`).join('')}</ul><h3>用这些情境验证</h3><ol>${f.cases.map(x=>`<li>${esc(x)}</li>`).join('')}</ol><p class="sub">先写预期，再运行；新规则通过后，复查第10页的旧功能。</p><div class="depth-return"><a href="#lesson=${l.id}&page=10">← 返回第10页补齐共同核心</a><a href="#lesson=${l.id}&page=16">去第16页记录核心核验 →</a></div></aside><section class="depth-extension" aria-label="深化任务与答案">${beginnerDeep(l,14)}${workBox(l,'simple01-depth','记录新增规则、边界或失败结果，以及旧功能回归证据。')}${gamePageEvidence(l,14)}</section></div></div>`;
}

// Click to zoom images
document.addEventListener('click', e => {
  const img = e.target.closest('.gui-shot, .scene');
  if (img) {
    openZoomModal(img.src);
  }
});

function openZoomModal(src) {
  let modal = document.getElementById('zoomModal');
  if (!modal) {
    modal = document.createElement('div');
    modal.id = 'zoomModal';
    modal.className = 'zoom-modal';
    modal.innerHTML = `
      <button class="zoom-close" onclick="closeZoomModal()">&times;</button>
      <img id="zoomImg" src="" alt="放大截图">
    `;
    document.body.appendChild(modal);
    modal.addEventListener('click', e => {
      if (e.target === modal) closeZoomModal();
    });
  }
  document.getElementById('zoomImg').src = src;
  modal.classList.add('active');
}

function closeZoomModal() {
  const modal = document.getElementById('zoomModal');
  if (modal) modal.classList.remove('active');
}

document.addEventListener('keydown', e => {
  if (e.key === 'Escape') closeZoomModal();
});
