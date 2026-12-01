@echo off
chcp 65001 >nul
cd /d "%~dp0"
java -cp agent-camp.jar Game_Demo_1.DemoTaskServer
pause
