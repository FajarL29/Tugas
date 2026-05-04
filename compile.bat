@echo off
set MODULE_PATH=%~dp0lib
set SRC_PATH=%~dp0src
set OUT_PATH=%~dp0out

mkdir "%OUT_PATH%" 2>nul
mkdir "%OUT_PATH%\resources" 2>nul

pushd "%SRC_PATH%"
javac --module-path "%MODULE_PATH%" --add-modules javafx.base,javafx.controls,javafx.fxml -d "%OUT_PATH%" *.java models\*.java controllers\*.java
set COMPILE_RESULT=%ERRORLEVEL%
popd

if %COMPILE_RESULT% EQU 0 (
    echo Copying resources...
    copy "%SRC_PATH%\resources\resources\*.fxml" "%OUT_PATH%\resources\" >nul
    copy "%SRC_PATH%\resources\*.css" "%OUT_PATH%\resources\" >nul
    echo Compilation successful!
    echo Run with: run.bat
) else (
    echo Compilation failed!
)