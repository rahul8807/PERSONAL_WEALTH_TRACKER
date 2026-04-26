$ErrorActionPreference = "Stop"
New-Item -ItemType Directory -Force .github/hooks/logs | Out-Null

$raw = [Console]::In.ReadToEnd()
$data = $null
try { $data = $raw | ConvertFrom-Json } catch { $data = [pscustomobject]@{} }

$tool = [string]$data.toolName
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

$warnings = New-Object System.Collections.Generic.List[string]
if ($result -eq "success" -and $path -and (Test-Path $path)) {
  $txt = Get-Content -Raw $path
  if ($txt -match 'WebSecurityConfigurerAdapter') { $warnings.Add('Deprecated Spring Security API detected: WebSecurityConfigurerAdapter') }
  if ($txt -match 'com\.microsoft\.azure') { $warnings.Add('Azure SDK v1 reference detected: com.microsoft.azure') }
  if ($txt -match 'spring-cloud-sleuth') { $warnings.Add('Sleuth reference detected; use Micrometer Tracing with OTel bridge') }
  $secretPatternSingle = "(?i)(password|secret|token)\\s*[:=]\\s*'[^']+'"
  $secretPatternDouble = '(?i)(password|secret|token)\s*[:=]\s*"[^"]+"'
  if ((($txt -match $secretPatternSingle) -or ($txt -match $secretPatternDouble)) -and $txt -notmatch "\\$\\{") {
    $warnings.Add('Possible hardcoded secret literal detected')
  }
}

foreach ($w in $warnings) {
  $entry = [ordered]@{
    ts = [DateTime]::UtcNow.ToString("o")
    event = "postToolUse:compliance"
    tool = $tool
    path = $path
    warning = $w
  }
  $json = $entry | ConvertTo-Json -Compress
  Add-Content .github/hooks/logs/audit.jsonl $json
  Add-Content .github/hooks/logs/compliance-warnings.log ("{0} {1} {2}" -f $entry.ts, $path, $w)
}
