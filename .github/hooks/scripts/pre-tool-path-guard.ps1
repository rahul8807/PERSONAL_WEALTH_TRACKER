$ErrorActionPreference = "Stop"
$raw = [Console]::In.ReadToEnd()
$data = $null
try { $data = $raw | ConvertFrom-Json } catch { $data = [pscustomobject]@{} }

$tool = [string]$data.toolName
$argsObj = $null
try {
  $argsObj = ([string]$data.toolArgs) | ConvertFrom-Json
} catch {
  $argsObj = [pscustomobject]@{}
}

$path = ""
foreach ($k in @("path","file","filepath","targetPath")) {
  if ($argsObj.PSObject.Properties.Name -contains $k -and $argsObj.$k) {
    $path = [string]$argsObj.$k
    break
  }
}
if (-not $path -and $argsObj.PSObject.Properties.Name -contains "files" -and $argsObj.files.Count -gt 0) {
  $path = [string]$argsObj.files[0]
}

if (@("edit","write","multiEdit","apply_patch") -contains $tool -and $path) {
  if ($path -notmatch '^(src/|test/|k8s/|\.github/|docs/|README\.md$|pom\.xml$)') {
    @{ permissionDecision = "deny"; permissionDecisionReason = "Path guard: edits are limited to src/, test/, k8s/, .github/, docs/, README.md, or pom.xml" } | ConvertTo-Json -Compress
    exit 0
  }
}

@{ permissionDecision = "allow" } | ConvertTo-Json -Compress
