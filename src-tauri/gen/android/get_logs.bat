@echo off
echo 正在从设备获取Tauri应用日志...
echo.

REM 创建本地日志目录
mkdir logs 2>nul

REM 从设备复制日志文件
adb pull /sdcard/Android/data/com.jiafengu2026.main/files/logs/tauri_app_log.txt logs\tauri_app_log.txt

if %errorlevel% == 0 (
    echo 日志文件已成功复制到本地 logs\tauri_app_log.txt
    echo.
    echo 打开日志文件...
    start logs\tauri_app_log.txt
) else (
    echo 无法从设备获取日志文件
    echo 请确保：
    echo 1. 设备已连接并启用USB调试
    echo 2. 应用已运行并生成了日志
    echo 3. 应用具有存储权限
    echo.
    echo 你可以手动在设备上查看以下路径的文件：
    echo /sdcard/Android/data/com.jiafengu2026.main/files/logs/tauri_app_log.txt
)

echo.
pause