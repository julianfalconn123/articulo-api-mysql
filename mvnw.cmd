@ECHO OFF
SETLOCAL

SET "MAVEN_VERSION=3.9.6"
SET "WRAPPER_DIR=%USERPROFILE%\.m2\wrapper\dists"
SET "MAVEN_HOME=%WRAPPER_DIR%\apache-maven-%MAVEN_VERSION%"
SET "MAVEN_CMD=%MAVEN_HOME%\bin\mvn.cmd"
SET "MAVEN_ZIP=%WRAPPER_DIR%\apache-maven-%MAVEN_VERSION%-bin.zip"
SET "MAVEN_URL=https://repo.maven.apache.org/maven2/org/apache/maven/apache-maven/%MAVEN_VERSION%/apache-maven-%MAVEN_VERSION%-bin.zip"

IF NOT EXIST "%MAVEN_CMD%" (
    ECHO Descargando Apache Maven %MAVEN_VERSION% por unica vez...
    IF NOT EXIST "%WRAPPER_DIR%" MKDIR "%WRAPPER_DIR%"
    powershell -NoProfile -ExecutionPolicy Bypass -Command "$ProgressPreference = 'SilentlyContinue'; [Net.ServicePointManager]::SecurityProtocol = [Net.SecurityProtocolType]::Tls12; Invoke-WebRequest -Uri '%MAVEN_URL%' -OutFile '%MAVEN_ZIP%'; Expand-Archive -Path '%MAVEN_ZIP%' -DestinationPath '%WRAPPER_DIR%' -Force; Remove-Item '%MAVEN_ZIP%' -Force"
)

CALL "%MAVEN_CMD%" %*
