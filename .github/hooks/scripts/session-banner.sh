#!/usr/bin/env bash
set -euo pipefail

cat << 'EOF'
COPILOT POLICY ACTIVE
----------------------------------------
- Prompts and tool events may be locally audited.
- Destructive commands and secret-exfil patterns are blocked.
- File edits are restricted to approved repository paths.
- Security and workflow checks run after edit tools.
----------------------------------------
EOF
