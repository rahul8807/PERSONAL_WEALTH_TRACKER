# Copilot Hook Pack

Hook configuration is defined in `.github/hooks/policy.json`.

## Events configured
- `sessionStart`: policy banner + reminder prompt
- `userPromptSubmitted`: redacted prompt metadata audit logging
- `preToolUse`: command policy gate + path guard gate
- `postToolUse`: compliance scanner + workflow hygiene scanner
- `sessionEnd`: session summary logging

## Local logs
- `.github/hooks/logs/audit.jsonl`
- `.github/hooks/logs/compliance-warnings.log`
- `.github/hooks/logs/workflow-warnings.log`

These logs are intentionally gitignored.

## Notes
- `preToolUse` returns deny decisions in structured JSON.
- `postToolUse` hooks log warnings (they do not block tool output).
- This pack uses only currently documented hook events.
