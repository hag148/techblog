@echo off
REM TechBlog部署脚本 (Windows)

echo TechBlog部署脚本
echo =================
echo.

REM 检查Docker是否运行
docker info >nul 2>&1
if %errorlevel% neq 0 (
    echo 错误: Docker未运行，请先启动Docker
    pause
    exit /b 1
)

REM 进入backend目录
cd /d d:\CodeBuddy\techblog\backend

REM 选择部署模式
echo.
echo 请选择部署模式:
echo 1) 完整部署（包含数据库）
echo 2) 仅部署后端
echo 3) 仅部署前端
set /p mode="请输入选项 (1-3): "

if "%mode%"=="1" (
    echo 使用完整配置部署...
    docker-compose -f docker-compose-full.yml up -d
) else if "%mode%"=="2" (
    echo 仅部署后端...
    docker-compose -f docker-compose-backend.yml up -d
) else if "%mode%"=="3" (
    echo 仅部署前端...
    cd /d ..\frontend
    docker build -t techblog-frontend .
    docker run -p 5173:5173 --name techblog-frontend techblog-frontend
) else (
    echo 无效选项
    pause
    exit /b 1
)

echo.
echo 部署完成！
echo 后端地址: http://localhost:8080
echo 前端地址: http://localhost:5173
echo 数据库地址: localhost:5236
pause
