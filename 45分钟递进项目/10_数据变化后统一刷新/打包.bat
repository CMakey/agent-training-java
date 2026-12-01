@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -encoding UTF-8 -d out Game_Demo_1/*.java
if errorlevel 1 exit /b 1
jar --create --file 特工训练营.jar --main-class Game_Demo_1.CampWindow -C out .
