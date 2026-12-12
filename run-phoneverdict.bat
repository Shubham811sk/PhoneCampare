@echo off
title PhoneVerdict Server
cd /d "%~dp0"
start "" cmd /c "timeout /t 25 >nul & start http://localhost:8080"
call mvn spring-boot:run
pause