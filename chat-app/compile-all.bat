@echo off
echo Compiling all Java files...
javac *.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)
echo All files compiled successfully!
pause

