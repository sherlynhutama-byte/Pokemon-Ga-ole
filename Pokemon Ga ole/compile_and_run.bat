@echo off
echo Setting up Java environment...
set PATH=%PATH%;C:\Program Files\Microsoft\jdk-21.0.8.9-hotspot\bin

echo.
echo Compiling Java files...
javac *.java
if %errorlevel% neq 0 (
    echo Compilation failed!
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo Choose which program to run:
echo 1. Main game (Main.java)
echo 2. Double Rush Add-on (AddOn_DoubleRush.java)
echo 3. Save/Load Add-on (AddOn_SaveLoad.java)
echo 4. Exit
set /p choice="Enter your choice (1-4): "

if "%choice%"=="1" (
    echo Running Main game...
    java Main
) else if "%choice%"=="2" (
    echo Running Double Rush Add-on...
    java AddOn_DoubleRush
) else if "%choice%"=="3" (
    echo Running Save/Load Add-on...
    java AddOn_SaveLoad
) else if "%choice%"=="4" (
    echo Exiting...
    exit /b 0
) else (
    echo Invalid choice!
)

pause
