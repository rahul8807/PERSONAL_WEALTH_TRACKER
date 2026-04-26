$ErrorActionPreference = "Stop"
New-Item -ItemType Directory -Force .github/hooks/logs | Out-Null

$raw = [Console]::In.ReadToEnd()
$data = $null
try { $data = $raw | ConvertFrom-Json } catch { $data = [pscustomobject]@{} }

$result = [string]$data.toolResult.resultType
$argsObj = $null
try { $argsObj = ([string]$data.toolArgs) | ConvertFrom-Json } catch { $argsObj = [pscustomobject]@{} }

$path = ""
foreach ($k in @("path","file","filepath","targetPath")) {
  if ($argsObj.PSObject.Properties.Name -contains $k -and $argsObj.$k) {
    $path = [string]$argsObj.$k
    break
  }
}

if ($result -ne "success" -or -not $path.StartsWith('.github/workflows/') -or -not (Test-Path $path)) {
  exit 0
}

$txt = Get-Content -Raw $path
$warnings = New-Object System.Collections.Generic.List[string]
if ($txt -notmatch '(?m)^permissions\s*:') {
  $warnings.Add('Workflow missing top-level permissions block (least privilege recommended).')
}

$lines = $txt -split "`n"
foreach ($line in $lines) {
  if ($line -match 'uses:' -and $line -notmatch '@') {
    $warnings.Add("Action use without version pin detected: $($line.Trim())")
  }
}

foreach ($w in $warnings) {
  $entry = [ordered]@{
    ts = [DateTime]::UtcNow.ToString("o")
    event = "postToolUse:workflow-check"
    path = $path
    warning = $w
  }
  $json = $entry | ConvertTo-Json -Compress
  Add-Content .github/hooks/logs/audit.jsonl $json
  Add-Content .github/hooks/logs/workflow-warnings.log ("{0} {1} {2}" -f $entry.ts, $path, $w)
}
