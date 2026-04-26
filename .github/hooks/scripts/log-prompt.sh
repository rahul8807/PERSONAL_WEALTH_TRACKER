#!/usr/bin/env bash
set -euo pipefail
mkdir -p .github/hooks/logs

INPUT="$(cat)"

python3 - << 'PY' "$INPUT"
import json,sys,re,datetime,os
raw=sys.argv[1]
try:
    data=json.loads(raw)
except Exception:
    data={"raw": raw}
prompt = str(data.get("prompt") or data.get("initialPrompt") or data.get("text") or "")
redacted = prompt
patterns = [
    r"ghp_[A-Za-z0-9]{20,}",
    r"github_pat_[A-Za-z0-9_]{20,}",
    r"sk-[A-Za-z0-9]{20,}",
    r"(?i)(password|token|secret)\s*[:=]\s*[^\s,;]+",
]
for p in patterns:
    redacted = re.sub(p, "[REDACTED]", redacted)
entry = {
    "ts": datetime.datetime.utcnow().isoformat() + "Z",
    "event": "userPromptSubmitted",
    "cwd": data.get("cwd"),
    "promptPreview": redacted[:500],
    "promptLength": len(prompt),
}
os.makedirs('.github/hooks/logs', exist_ok=True)
with open('.github/hooks/logs/audit.jsonl', 'a', encoding='utf-8') as f:
    f.write(json.dumps(entry, ensure_ascii=True) + "\n")
PY
