#!/usr/bin/env bash
set -euo pipefail
mkdir -p .github/hooks/logs
INPUT="$(cat)"

python3 - << 'PY' "$INPUT"
import json,sys,datetime,os
raw=sys.argv[1]
try:
    data=json.loads(raw)
except Exception:
    data={"raw":raw}
entry={
  "ts": datetime.datetime.utcnow().isoformat()+"Z",
  "event": "sessionEnd",
  "reason": data.get("reason"),
  "cwd": data.get("cwd")
}
os.makedirs('.github/hooks/logs', exist_ok=True)
with open('.github/hooks/logs/audit.jsonl','a',encoding='utf-8') as f:
    f.write(json.dumps(entry, ensure_ascii=True)+"\n")
PY
