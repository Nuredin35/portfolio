@echo off
echo Compiling Server...
javac Server.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo Starting Chat Server...
java Server
pause

