#!/usr/bin/env bash
set -euo pipefail
mkdir -p .github/hooks/logs

INPUT="$(cat)"

DECISION=$(python3 - << 'PY' "$INPUT"
import json,sys,re,datetime,os
raw=sys.argv[1]
try:
    data=json.loads(raw)
except Exception:
    data={}

tool=(data.get("toolName") or "")
args=str(data.get("toolArgs") or "")
combined=(tool + " " + args).lower()

def deny(reason):
    entry={"ts": datetime.datetime.utcnow().isoformat()+"Z", "event":"preToolUse", "tool":tool, "decision":"deny", "reason":reason}
    os.makedirs('.github/hooks/logs', exist_ok=True)
    with open('.github/hooks/logs/audit.jsonl', 'a', encoding='utf-8') as f:
        f.write(json.dumps(entry, ensure_ascii=True)+"\n")
    print(json.dumps({"permissionDecision":"deny","permissionDecisionReason":reason}, ensure_ascii=True))
    sys.exit(0)

# 1) Destructive local/system commands
if re.search(r"\bgit\s+reset\s+--hard\b|\brm\s+-rf\s+/\b|\bmkfs\b|\bshutdown\b|\breboot\b|\bformat\b", combined):
    deny("Blocked by policy: destructive system or repository command detected.")

# 2) Secret exfiltration patterns
if re.search(r"id_rsa|\.pem\b|\.pfx\b|jwt[_-]?secret|azure[_-]client[_-]?secret|db[_-]?password", combined):
    if re.search(r"\b(cat|type|get-content|echo)\b", combined):
        deny("Blocked by policy: possible secret material exfiltration pattern detected.")

# 3) High-risk AKS operations
if re.search(r"kubectl\s+delete\s+namespace\b|kubectl\s+create\s+clusterrolebinding\b.*cluster-admin|kubectl\s+delete\s+crd\b", combined):
    deny("Blocked by policy: high-risk Kubernetes operation detected.")

# Allow (explicit allow is optional; deny is what is enforced)
print('{"permissionDecision":"allow"}')
PY
)

echo "$DECISION"
