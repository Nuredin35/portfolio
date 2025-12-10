@echo off
echo Compiling Client...
javac Client.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo Starting Chat Client...
java Client %*
pause

