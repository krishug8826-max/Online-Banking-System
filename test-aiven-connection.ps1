$ErrorActionPreference = "Stop"
$env:DB_URL = "jdbc:postgresql://pg-118ffb93-krishu-3c46.l.aivencloud.com:26392/defaultdb?sslmode=require"
$env:DB_USER = "avnadmin"
$secure = Read-Host "Aiven PostgreSQL password (input hidden)" -AsSecureString
$ptr = [Runtime.InteropServices.Marshal]::SecureStringToBSTR($secure)
try {
    $env:DB_PASSWORD = [Runtime.InteropServices.Marshal]::PtrToStringBSTR($ptr)
    $project = Split-Path -Parent $MyInvocation.MyCommand.Path
    $driver = Join-Path $env:USERPROFILE ".m2\repository\org\postgresql\postgresql\42.7.7\postgresql-42.7.7.jar"
    if (!(Test-Path $driver)) { throw "PostgreSQL JDBC driver not found. Run mvn clean package first." }
    Set-Location $project
    mvn -q -DskipTests compile
    if ($LASTEXITCODE -ne 0) { throw "Project compile failed." }
    $javaFile = Join-Path $env:TEMP "AivenConnectionCheck.java"
    @'
import java.sql.*;
public class AivenConnectionCheck {
  public static void main(String[] args) {
    try (Connection c = DriverManager.getConnection(System.getenv("DB_URL"), System.getenv("DB_USER"), System.getenv("DB_PASSWORD"));
         Statement s = c.createStatement();
         ResultSet r = s.executeQuery("SELECT current_database(), current_user, version()")) {
      if (r.next()) {
        System.out.println("DATABASE_CONNECTION=SUCCESS");
        System.out.println("DATABASE=" + r.getString(1));
        System.out.println("USER=" + r.getString(2));
        System.out.println("POSTGRESQL=" + r.getString(3).split(" ")[1]);
      }
    } catch (Exception e) {
      System.out.println("DATABASE_CONNECTION=FAILED");
      System.out.println("ERROR=" + e.getClass().getSimpleName() + ": " + e.getMessage());
      System.exit(2);
    }
  }
}
'@ | Set-Content -Path $javaFile -Encoding ASCII
    & javac -cp $driver $javaFile
    if ($LASTEXITCODE -ne 0) { throw "Connection test compile failed." }
    & java -cp "$env:TEMP;$driver" AivenConnectionCheck
    if ($LASTEXITCODE -ne 0) { throw "Database authentication/connection test failed." }
} catch {
    Write-Host $_.Exception.Message -ForegroundColor Red
} finally {
    $env:DB_PASSWORD = $null
    if ($ptr -ne [IntPtr]::Zero) { [Runtime.InteropServices.Marshal]::ZeroFreeBSTR($ptr) }
    Remove-Item (Join-Path $env:TEMP "AivenConnectionCheck.java") -ErrorAction SilentlyContinue
    Remove-Item (Join-Path $env:TEMP "AivenConnectionCheck.class") -ErrorAction SilentlyContinue
}
Write-Host "Press Enter to close."
[void](Read-Host)
