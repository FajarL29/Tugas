@echo off
set MODULE_PATH=%~dp0lib
set OUT_PATH=%~dp0out

java --module-path "%MODULE_PATH%;%OUT_PATH%" --module SmartStudyAI/app.Main --enable-native-access=javafx.graphics