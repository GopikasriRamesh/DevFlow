@echo off
chcp 65001 > nul
echo 🛠️  [1/3] Compiling DevFlow Source Code...

rem Compile all packages explicitly relative to the root directory
javac -sourcepath src src/main/*.java src/filetools/*.java src/utils/*.java src/security/*.java src/productivity/*.java src/notes/*.java

if %errorlevel% neq 0 (
    echo ❌ Compilation failed! Check your errors above.
    pause
    exit /b %errorlevel%
)

echo 📄 [2/3] Creating Manifest File...
rem Create a temporary manifest file declaring our Main Class entry point
echo Main-Class: main.main> manifest.txt

echo 📦 [3/3] Packaging into Runnable DevFlow.jar...
rem Change directory to src so we capture the compiled binary packages nicely
cd src
jar cvfm ../DevFlow.jar ../manifest.txt main/*.class filetools/*.class utils/*.class security/*.class productivity/*.class notes/*.class > nul
cd ..

rem Clean up the temporary manifest file
del manifest.txt

echo.
echo ===================================================
echo ✨ SUCCESS! DevFlow.jar has been generated. ✨
echo Location: E:\DevFlow\DevFlow.jar
echo ===================================================
echo.

set /p choice="Do you want to launch the production JAR right now? (y/n): "
if /i "%choice%"=="y" (
    echo 🚀 Running: java -jar DevFlow.jar
    java -jar DevFlow.jar
)