$ErrorActionPreference = "Stop"
New-Item -ItemType Directory -Force .github/hooks/logs | Out-Null

$raw = [Console]::In.ReadToEnd()
$data = $null
try { $data = $raw | ConvertFrom-Json } catch { $data = [pscustomobject]@{} }

$tool = [string]$data.toolName
$args = [string]$data.toolArgs
$combined = ($tool + " " + $args).ToLowerInvariant()

function Deny([string]$reason) {
  $entry = [ordered]@{
    ts = [DateTime]::UtcNow.ToString("o")
    event = "preToolUse"
    tool = $tool
    decision = "deny"
    reason = $reason
  }
  $entry | ConvertTo-Json -Compress | Add-Content .github/hooks/logs/audit.jsonl
  @{ permissionDecision = "deny"; permissionDecisionReason = $reason } | ConvertTo-Json -Compress
  exit 0
}

if ($combined -match '\bgit\s+reset\s+--hard\b|\brm\s+-rf\s+/\b|\bmkfs\b|\bshutdown\b|\breboot\b|\bformat\b') {
  Deny "Blocked by policy: destructive system or repository command detected."
}

if ($combined -match 'id_rsa|\.pem\b|\.pfx\b|jwt[_-]?secret|azure[_-]client[_-]?secret|db[_-]?password') {
  if ($combined -match '\b(cat|type|get-content|echo)\b') {
    Deny "Blocked by policy: possible secret material exfiltration pattern detected."
  }
}

if ($combined -match 'kubectl\s+delete\s+namespace\b|kubectl\s+create\s+clusterrolebinding\b.*cluster-admin|kubectl\s+delete\s+crd\b') {
  Deny "Blocked by policy: high-risk Kubernetes operation detected."
}

@{ permissionDecision = "allow" } | ConvertTo-Json -Compress
