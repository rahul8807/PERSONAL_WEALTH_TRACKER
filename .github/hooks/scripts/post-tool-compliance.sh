#!/usr/bin/env bash
set -euo pipefail
mkdir -p .github/hooks/logs
INPUT="$(cat)"

python3 - << 'PY' "$INPUT"
import json,sys,os,re,datetime
raw=sys.argv[1]
try:
    data=json.loads(raw)
except Exception:
    data={}

tool=(data.get("toolName") or "")
result=((data.get("toolResult") or {}).get("resultType") or "")
args_raw=data.get("toolArgs") or "{}"
try:
    args=json.loads(args_raw) if isinstance(args_raw,str) else args_raw
except Exception:
    args={}
path=args.get("path") or args.get("file") or args.get("filepath") or args.get("targetPath") or ""

warnings=[]
if result == "success" and path and os.path.exists(path):
    try:
        txt=open(path,'r',encoding='utf-8',errors='ignore').read()
        if 'WebSecurityConfigurerAdapter' in txt:
            warnings.append('Deprecated Spring Security API detected: WebSecurityConfigurerAdapter')
        if 'com.microsoft.azure' in txt:
            warnings.append('Azure SDK v1 reference detected: com.microsoft.azure')
        if 'spring-cloud-sleuth' in txt:
            warnings.append('Sleuth reference detected; use Micrometer Tracing with OTel bridge')
        if re.search(r'(?i)(password|secret|token)\s*[:=]\s*["\'](?!\$\{)[^"\']+["\']', txt):
            warnings.append('Possible hardcoded secret literal detected')
    except Exception as e:
        warnings.append(f'Compliance hook read error: {e}')

if warnings:
    os.makedirs('.github/hooks/logs', exist_ok=True)
    for w in warnings:
        entry={"ts":datetime.datetime.utcnow().isoformat()+"Z","event":"postToolUse:compliance","tool":tool,"path":path,"warning":w}
        with open('.github/hooks/logs/audit.jsonl','a',encoding='utf-8') as f:
            f.write(json.dumps(entry, ensure_ascii=True)+"\n")
        with open('.github/hooks/logs/compliance-warnings.log','a',encoding='utf-8') as f:
            f.write(f"{entry['ts']} {path} {w}\n")
PY
