# TechBlog Skill

TechBlog技术博客项目助手，提供项目导航、开发、部署和运维相关功能。

## 功能特性

- **项目导航**：快速了解项目结构和代码组织
- **开发支持**：启动后端/前端、运行测试、构建项目
- **数据库操作**：数据库初始化、表结构管理
- **部署运维**：Docker部署、环境配置
- **API文档**：完整的接口参考文档

## 文件结构

```
techblog/
├── SKILL.md                    # Skill主文件
├── references/                 # 参考文档
│   ├── architecture.md         # 项目架构参考
│   └── api-reference.md        # API接口参考
└── scripts/                    # 脚本工具
    ├── deploy.sh               # Linux/Mac部署脚本
    ├── deploy.bat              # Windows部署脚本
    ├── init-database.sh        # Linux/Mac数据库初始化
    ├── init-database.bat       # Windows数据库初始化
    ├── start-project.sh        # Linux/Mac项目启动
    └── start-project.bat       # Windows项目启动
```

## 使用方法

### 1. 导航项目

当需要了解项目结构或查找特定功能时，此skill会自动加载并提供项目概览。

### 2. 启动项目

**Windows**:
```bash
.\scripts\start-project.bat
```

**Linux/Mac**:
```bash
chmod +x scripts/start-project.sh
./scripts/start-project.sh
```

### 3. 部署项目

**Windows**:
```bash
.\scripts\deploy.bat
```

**Linux/Mac**:
```bash
chmod +x scripts/deploy.sh
./scripts/deploy.sh
```

### 4. 初始化数据库

**Windows**:
```bash
.\scripts\init-database.bat
```

**Linux/Mac**:
```bash
chmod +x scripts/init-database.sh
./scripts/init-database.sh
```

## 参考文档

- `references/architecture.md` - 查看项目架构、技术栈、数据库设计
- `references/api-reference.md` - 查看完整的API接口文档

## 常用命令

### 后端命令

```bash
cd backend
mvn spring-boot:run    # 启动后端
mvn test              # 运行测试
mvn clean package     # 构建后端
```

### 前端命令

```bash
cd frontend
npm install           # 安装依赖
npm run dev           # 启动开发服务器
npm run build         # 构建生产版本
```

## 技术栈

- **后端**: Spring Boot 3.2.0 + Java 21 + 达梦数据库
- **前端**: Vue 3 + TypeScript + Vite

## 项目地址

- 后端API: http://localhost:8080
- 前端应用: http://localhost:5173
- API文档: http://localhost:8080/swagger-ui.html

## 注意事项

1. 需要Java 21或更高版本
2. 需要Node.js 16或更高版本
3. 需要达梦数据库运行在localhost:5236
4. Windows用户需要管理员权限运行某些脚本
