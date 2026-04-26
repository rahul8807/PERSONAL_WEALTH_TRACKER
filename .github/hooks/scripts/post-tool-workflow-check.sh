#!/usr/bin/env bash
set -euo pipefail
mkdir -p .github/hooks/logs
INPUT="$(cat)"

python3 - << 'PY' "$INPUT"
import json,sys,os,datetime,re
raw=sys.argv[1]
try:
    data=json.loads(raw)
except Exception:
    data={}
result=((data.get("toolResult") or {}).get("resultType") or "")
args_raw=data.get("toolArgs") or "{}"
try:
    args=json.loads(args_raw) if isinstance(args_raw,str) else args_raw
except Exception:
    args={}
path=args.get("path") or args.get("file") or args.get("filepath") or args.get("targetPath") or ""
if not (result == 'success' and path.startswith('.github/workflows/') and os.path.exists(path)):
    sys.exit(0)

txt=open(path,'r',encoding='utf-8',errors='ignore').read()
w=[]
if re.search(r'(?m)^permissions\s*:', txt) is None:
    w.append('Workflow missing top-level permissions block (least privilege recommended).')
for line in txt.splitlines():
    if 'uses:' in line and '@' not in line:
        w.append('Action use without version pin detected: ' + line.strip())

if w:
    for item in w:
        entry={"ts":datetime.datetime.utcnow().isoformat()+"Z","event":"postToolUse:workflow-check","path":path,"warning":item}
        with open('.github/hooks/logs/audit.jsonl','a',encoding='utf-8') as f:
            f.write(json.dumps(entry, ensure_ascii=True)+"\n")
        with open('.github/hooks/logs/workflow-warnings.log','a',encoding='utf-8') as f:
            f.write(f"{entry['ts']} {path} {item}\n")
PY
