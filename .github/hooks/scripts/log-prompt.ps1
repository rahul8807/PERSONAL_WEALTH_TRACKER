$ErrorActionPreference = "Stop"
New-Item -ItemType Directory -Force .github/hooks/logs | Out-Null

$raw = [Console]::In.ReadToEnd()
$data = $null
try { $data = $raw | ConvertFrom-Json } catch { $data = [pscustomobject]@{ raw = $raw } }

$prompt = ""
if ($data.PSObject.Properties.Name -contains "prompt") { $prompt = [string]$data.prompt }
elseif ($data.PSObject.Properties.Name -contains "initialPrompt") { $prompt = [string]$data.initialPrompt }
elseif ($data.PSObject.Properties.Name -contains "text") { $prompt = [string]$data.text }

$redacted = $prompt
$patterns = @(
  'ghp_[A-Za-z0-9]{20,}',
  'github_pat_[A-Za-z0-9_]{20,}',
  'sk-[A-Za-z0-9]{20,}',
  '(?i)(password|token|secret)\s*[:=]\s*[^\s,;]+'
)
foreach ($p in $patterns) {
  $redacted = [regex]::Replace($redacted, $p, '[REDACTED]')
}

$entry = [ordered]@{
  ts = [DateTime]::UtcNow.ToString("o")
  event = "userPromptSubmitted"
  cwd = $data.cwd
  promptPreview = $redacted.Substring(0, [Math]::Min(500, $redacted.Length))
  promptLength = $prompt.Length
}

$entry | ConvertTo-Json -Compress | Add-Content .github/hooks/logs/audit.jsonl
