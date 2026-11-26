$ErrorActionPreference = 'Stop'
$homeDir = 'C:\apache-tomcat-10.1.50'
$baseDir = 'C:\banking-test-tomcat'
$projectDir = Split-Path -Parent $MyInvocation.MyCommand.Path
$war = Join-Path $projectDir 'target\online-banking.war'
if (!(Test-Path (Join-Path $homeDir 'bin\catalina.bat'))) { throw 'Tomcat 10.1.50 not found.' }
if (!(Test-Path $war)) { throw 'WAR file not found. Run mvn clean package first.' }
if (Get-NetTCPConnection -LocalPort 8091 -State Listen -ErrorAction SilentlyContinue) { throw 'Port 8091 is already in use.' }
New-Item -ItemType Directory -Force -Path $baseDir, (Join-Path $baseDir 'webapps'), (Join-Path $baseDir 'logs'), (Join-Path $baseDir 'temp'), (Join-Path $baseDir 'work') | Out-Null
Copy-Item (Join-Path $homeDir 'conf') (Join-Path $baseDir 'conf') -Recurse -Force
$serverXml = Join-Path $baseDir 'conf\server.xml'
$xml = Get-Content $serverXml -Raw
$xml = $xml -replace '<Server port="8005"', '<Server port="8006"'
$xml = $xml -replace 'port="8090"', 'port="8091"'
$xml = $xml -replace 'port="8080"', 'port="8091"'
$xml = $xml -replace 'port="8009"', 'port="8010"'
Set-Content -Path $serverXml -Value $xml -Encoding UTF8
Copy-Item $war (Join-Path $baseDir 'webapps\online-banking.war') -Force
$env:CATALINA_HOME = $homeDir
$env:CATALINA_BASE = $baseDir
$env:DB_URL = 'jdbc:postgresql://pg-118ffb93-krishu-3c46.l.aivencloud.com:26392/defaultdb?sslmode=require'
$env:DB_USER = 'avnadmin'
$secure = Read-Host 'Aiven PostgreSQL password (input hidden)' -AsSecureString
$ptr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secure)
try {
    $env:DB_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptr)
    Write-Host 'Starting isolated test server at http://localhost:8091/online-banking/' -ForegroundColor Green
    Write-Host 'Keep this window open during testing. Press Ctrl+C to stop.' -ForegroundColor Yellow
    & (Join-Path $homeDir 'bin\catalina.bat') run
} finally {
    $env:DB_PASSWORD = $null
    if ($ptr -ne [IntPtr]::Zero) { [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptr) }
}
