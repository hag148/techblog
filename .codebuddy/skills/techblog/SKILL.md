---
name: techblog
description: TechBlog技术博客项目助手。用于导航和操作TechBlog技术博客系统，包括后端和前端开发、数据库操作、部署和运维任务。当用户需要与TechBlog项目交互时使用此skill。
---

# TechBlog技术博客项目助手

## 项目概述

TechBlog是一个个人技术博客系统，包含前后端两部分：

- **后端**：Spring Boot 3.2.0 + Java 21 + 达梦数据库
- **前端**：Vue 3 + TypeScript + Vite

## 项目结构

```
techblog/
├── backend/           # 后端服务
│   ├── src/main/java/com/techblog/backend/
│   │   ├── controller/    # REST API控制器
│   │   ├── entity/        # JPA实体类
│   │   ├── repository/    # 数据访问层
│   │   ├── service/       # 业务逻辑层
│   │   ├── config/        # 配置类
│   │   └── exception/     # 异常处理
│   ├── src/main/resources/
│   │   └── application.yml
│   └── pom.xml
├── frontend/          # 前端应用
│   ├── src/
│   │   ├── components/   # Vue组件
│   │   ├── views/        # 页面视图
│   │   ├── router/       # 路由配置
│   │   └── api/          # API接口
│   ├── package.json
│   └── vite.config.ts
└── docs/              # 项目文档
```

## 常用操作

### 启动项目

#### 启动后端

```bash
cd backend
mvn spring-boot:run
```

或使用Windows批处理文件：

```bash
cd backend
start.bat
```

后端默认运行在 `http://localhost:8080`

#### 启动前端

```bash
cd frontend
npm install
npm run dev
```

前端默认运行在 `http://localhost:5173`

### 运行测试

```bash
cd backend
mvn test
```

### 构建项目

#### 构建后端

```bash
cd backend
mvn clean package
```

#### 构建前端

```bash
cd frontend
npm run build
```

## 代码导航

### 查找特定功能

使用以下模式查找代码：

- **文章相关**：搜索 `Article`、`ArticleController`、`ArticleService`
- **分类相关**：搜索 `Category`、`CategoryController`、`CategoryService`
- **评论相关**：搜索 `Comment`、`CommentController`、`CommentService`
- **数据库操作**：搜索 `Repository` 接口

### 查看API端点

主要API端点位于 `backend/src/main/java/com/techblog/backend/controller/` 目录下的控制器类。

## 数据库操作

### 数据库配置

数据库配置在 `backend/src/main/resources/application.yml`：

```yaml
spring:
  datasource:
    url: jdbc:dm://localhost:5236
    username: SYSDBA
    password: 123456
```

### 数据库表结构

主要表：
- `articles` - 文章表
- `categories` - 分类表
- `comments` - 评论表
- `tags` - 标签表
- `article_tags` - 文章标签关联表

## 部署与运维

### Docker部署

项目包含多个Docker配置文件：

- `docker-compose.yml` - 完整配置
- `docker-compose-simple.yml` - 简化配置
- `docker-compose-backend.yml` - 仅后端

使用Docker Compose启动：

```bash
cd backend
docker-compose up -d
```

### 环境变量

关键环境变量：
- `DB_HOST` - 数据库主机
- `DB_PORT` - 数据库端口
- `DB_USERNAME` - 数据库用户名
- `DB_PASSWORD` - 数据库密码

## 常见问题

### 后端启动失败

1. 检查数据库是否运行
2. 验证 `application.yml` 中的数据库连接信息
3. 检查Java版本（需要Java 21）

### 前端无法连接后端

1. 确保后端正在运行
2. 检查CORS配置
3. 验证前端API配置

### 数据库连接问题

1. 确认达梦数据库服务已启动
2. 检查端口5236是否开放
3. 验证用户名和密码

## 参考文档

详细文档请参考 `docs/` 目录下的文件：
- 01-项目概述与需求分析.md
- 02-系统设计.md
- 03-架构设计.md
- 04-数据库设计.md
- 05-接口文档.md
- 06-代码审查.md
- 07-安全分析.md
- 08-部署与运维.md
