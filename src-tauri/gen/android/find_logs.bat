@echo off
echo 正在查找Tauri应用日志文件...
echo.

REM 查找日志文件
adb shell "find /sdcard -name 'tauri_app_log.txt' 2>/dev/null"
echo.

echo 如果上述命令没有找到文件，请尝试以下命令：
echo adb shell "ls -la /sdcard/Android/data/com.jiafengu2026.main/files/logs/"
echo.

echo 或者在设备上手动查看以下路径：
echo /sdcard/Android/data/com.jiafengu2026.main/files/logs/tauri_app_log.txt
echo.

pause