#!/usr/bin/env bash
set -euo pipefail

INPUT="$(cat)"

python3 - << 'PY' "$INPUT"
import json,sys,re
raw=sys.argv[1]
try:
    data=json.loads(raw)
except Exception:
    data={}

tool=(data.get("toolName") or "")
args_raw=data.get("toolArgs") or "{}"
try:
    args=json.loads(args_raw) if isinstance(args_raw,str) else args_raw
except Exception:
    args={}

# best-effort path extraction across tools
path = args.get("path") or args.get("file") or args.get("filepath") or args.get("targetPath") or ""
if not path and isinstance(args.get("files"), list) and args.get("files"):
    path = str(args.get("files")[0])

if tool.lower() in {"edit","write","multiedit","apply_patch"} and path:
    allow = re.match(r'^(src/|test/|k8s/|\.github/|docs/|README\.md$|pom\.xml$)', path)
    if not allow:
        print(json.dumps({
            "permissionDecision":"deny",
            "permissionDecisionReason":"Path guard: edits are limited to src/, test/, k8s/, .github/, docs/, README.md, or pom.xml"
        }, ensure_ascii=True))
        sys.exit(0)

print('{"permissionDecision":"allow"}')
PY
