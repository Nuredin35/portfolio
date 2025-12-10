@echo off
echo Compiling Client GUI...
javac ClientGUI.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo Starting Chat Client (GUI)...
java ClientGUI
pause

