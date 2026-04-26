$ErrorActionPreference = "Stop"
New-Item -ItemType Directory -Force .github/hooks/logs | Out-Null

$raw = [Console]::In.ReadToEnd()
$data = $null
try { $data = $raw | ConvertFrom-Json } catch { $data = [pscustomobject]@{ raw = $raw } }

$entry = [ordered]@{
  ts = [DateTime]::UtcNow.ToString("o")
  event = "sessionEnd"
  reason = $data.reason
  cwd = $data.cwd
}
$entry | ConvertTo-Json -Compress | Add-Content .github/hooks/logs/audit.jsonl
