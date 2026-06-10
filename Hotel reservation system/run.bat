@echo off
echo Compiling the Hotel Reservation System...
if not exist out mkdir out
javac -d out src/models/*.java src/utils/*.java src/services/*.java src/main/*.java
if %ERRORLEVEL% EQU 0 (
    echo Compilation successful! Running application...
    echo ------------------------------------------------
    java -cp out main.Main
) else (
    echo Compilation failed.
)
pause
