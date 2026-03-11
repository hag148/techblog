# TechBlog Skill 使用说明

## Skill概述

TechBlog Skill是一个为TechBlog技术博客项目设计的专业助手，提供从项目导航、开发、部署到运维的全流程支持。

## Skill内容

### 1. SKILL.md
- 项目概述和技术栈
- 项目结构说明
- 常用操作指南
- 代码导航方法
- 数据库操作说明
- 部署与运维指南
- 常见问题解答

### 2. 参考文档 (references/)
- **architecture.md**: 项目架构、技术栈、数据库设计、API设计规范
- **api-reference.md**: 完整的API接口文档，包含所有端点的请求/响应示例

### 3. 脚本工具 (scripts/)
- **deploy.sh / deploy.bat**: 项目部署脚本（支持Docker）
- **init-database.sh / init-database.bat**: 数据库初始化脚本
- **start-project.sh / start-project.bat**: 项目启动脚本
- **package_skill.py**: Skill打包脚本
- **execute_package.py**: 执行打包的脚本

## 使用场景

### 场景1: 项目导航
当需要了解项目结构或查找特定功能时，skill会自动加载并提供：
- 项目整体结构
- 各模块功能说明
- 代码组织方式

### 场景2: 快速启动
需要快速启动项目时：
```bash
# Windows
.\scripts\start-project.bat

# Linux/Mac
chmod +x scripts/start-project.sh
./scripts/start-project.sh
```

### 场景3: 部署项目
需要部署项目到生产环境时：
```bash
# Windows
.\scripts\deploy.bat

# Linux/Mac
chmod +x scripts/deploy.sh
./scripts/deploy.sh
```

### 场景4: 数据库操作
需要初始化数据库时：
```bash
# Windows
.\scripts\init-database.bat

# Linux/Mac
chmod +x scripts/init-database.sh
./scripts/init-database.sh
```

### 场景5: 查看API文档
需要了解API接口时，参考 `references/api-reference.md` 文件，包含：
- 所有RESTful API端点
- 请求/响应示例
- 错误码说明

## 技术栈

### 后端
- Spring Boot 3.2.0
- Java 21
- Spring Data JPA
- 达梦数据库（兼容Oracle）

### 前端
- Vue 3
- TypeScript
- Vite
- Vue Router 4

## 项目地址

- **后端API**: http://localhost:8080
- **前端应用**: http://localhost:5173
- **API文档**: http://localhost:8080/swagger-ui.html

## 依赖要求

- Java 21或更高版本
- Node.js 16或更高版本
- 达梦数据库（运行在localhost:5236）
- Docker（可选，用于容器化部署）

## 文件说明

### SKILL.md
Skill的主文件，包含所有核心信息。当用户与TechBlog项目交互时，Claude会自动加载此文件。

### references/
存放参考文档，包含架构设计和API文档。这些文档会在需要时被加载到上下文中。

### scripts/
存放可执行的脚本工具，包括：
- 部署脚本
- 数据库初始化脚本
- 项目启动脚本
- 打包脚本

### assets/
存放资源文件（当前为空，可扩展）

## 注意事项

1. **权限问题**: Windows用户在运行某些脚本时可能需要管理员权限
2. **环境变量**: 确保Java和Node.js已正确配置到PATH环境变量
3. **数据库连接**: 确保达梦数据库服务正在运行
4. **端口占用**: 默认端口8080（后端）和5173（前端），确保端口未被占用

## 扩展Skill

如果需要扩展此skill，可以：

1. 在 `references/` 目录添加新的参考文档
2. 在 `scripts/` 目录添加新的脚本工具
3. 在 `assets/` 目录添加资源文件
4. 更新 `SKILL.md` 文件

## 版本信息

- **Skill版本**: 1.0.0
- **TechBlog版本**: 1.0.0
- **创建日期**: 2026-03-11
