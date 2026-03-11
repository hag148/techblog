@echo off
REM TechBlog项目启动脚本 (Windows)

echo TechBlog项目启动脚本
echo ====================

REM 检查Java版本
echo 检查Java版本...
java -version 2>&1 | findstr /C:"version" >nul
if %errorlevel% neq 0 (
    echo 错误: Java未安装，请先安装Java 21
    pause
    exit /b 1
)

for /f "tokens=3" %%i in ('java -version 2^>^&1 ^| findstr /C:"version"') do set JAVA_VERSION=%%i
set JAVA_VERSION=%JAVA_VERSION:"=%
for /f "tokens=1" %%i in ("%JAVA_VERSION%") do set JAVA_VERSION=%%i

echo Java版本: %JAVA_VERSION%

REM 检查Node.js版本
echo 检查Node.js版本...
node -v >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: Node.js未安装，请先安装Node.js
    pause
    exit /b 1
)

for /f "tokens=*" %%i in ('node -v') do set NODE_VERSION=%%i
echo Node.js版本: %NODE_VERSION%

REM 启动后端
echo.
echo 启动后端服务...
cd /d d:\CodeBuddy\techblog\backend
start "TechBlog Backend" cmd /k "mvn spring-boot:run"
echo 等待后端启动...
timeout /t 10 /nobreak >nul

REM 检查后端是否启动成功
curl -s http://localhost:8080/actuator/health >nul 2>&1
if %errorlevel% equ 0 (
    echo 后端启动成功！
) else (
    echo 警告: 后端启动可能失败，请检查窗口
)

REM 启动前端
echo.
echo 启动前端服务...
cd /d d:\CodeBuddy\techblog\frontend
call npm install
start "TechBlog Frontend" cmd /k "npm run dev"
echo 等待前端启动...
timeout /t 5 /nobreak >nul

REM 检查前端是否启动成功
curl -s http://localhost:5173 >nul 2>&1
if %errorlevel% equ 0 (
    echo 前端启动成功！
) else (
    echo 警告: 前端启动可能失败，请检查窗口
)

echo.
echo ====================================
echo TechBlog项目启动完成！
echo ====================================
echo 后端地址: http://localhost:8080
echo 前端地址: http://localhost:5173
echo API文档: http://localhost:8080/swagger-ui.html
echo.
echo 按任意键关闭此窗口...
pause >nul
