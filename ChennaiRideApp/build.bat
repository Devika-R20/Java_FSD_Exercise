@echo off
setlocal
cd /d "%~dp0"

echo Compiling ChennaiRideApp...
if exist out rmdir /s /q out
mkdir out

powershell -NoProfile -ExecutionPolicy Bypass -Command "$files = Get-ChildItem -Path 'src' -Recurse -Filter '*.java' | ForEach-Object { $_.FullName }; & javac --release 17 -d 'out' $files; exit $LASTEXITCODE"
if errorlevel 1 (
    echo.
    echo Build failed. Please check the Java compiler errors above.
    pause
    exit /b 1
)

echo.
echo Build successful. Starting ChennaiRideApp...
java -cp out com.ridehailing.app.ChennaiRideApp
pause
