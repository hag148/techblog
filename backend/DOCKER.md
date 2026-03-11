# Docker 部署指南

## 前置要求

- Docker 20.10+
- Docker Compose 2.0+

## 快速开始

### 1. 启动数据库和后端服务

使用完整的docker-compose配置文件启动所有服务：

```bash
cd d:/CodeBuddy/techblog/backend
docker-compose -f docker-compose-full.yml up -d
```

### 2. 查看服务状态

```bash
docker-compose -f docker-compose-full.yml ps
```

### 3. 查看日志

```bash
# 查看所有服务日志
docker-compose -f docker-compose-full.yml logs -f

# 查看数据库日志
docker-compose -f docker-compose-full.yml logs dm8

# 查看后端日志
docker-compose -f docker-compose-full.yml logs techblog-backend
```

## 单独启动服务

### 只启动数据库

```bash
docker-compose -f docker-compose.yml up -d
```

### 只启动后端服务

```bash
docker-compose -f docker-compose-backend.yml up -d
```

## 停止服务

```bash
# 停止所有服务
docker-compose -f docker-compose-full.yml down

# 停止并删除数据卷
docker-compose -f docker-compose-full.yml down -v
```

## 服务访问地址

- **达梦数据库**：`jdbc:dm://localhost:5236`
  - 用户名：`SYSDBA`
  - 密码：`SYSDBA`
  - 数据库名：`techblog`

- **后端API**：`http://localhost:8080`
  - API文档：`http://localhost:8080/api/articles`
  - 健康检查：`http://localhost:8080/actuator/health`

## 数据持久化

数据库数据存储在Docker卷 `dm8_data` 中，即使容器停止，数据也不会丢失。

## 环境变量配置

### 数据库配置

在 `docker-compose-full.yml` 中可以修改：

```yaml
environment:
  - SPRING_DATASOURCE_URL=jdbc:dm://dm8:5236
  - SPRING_DATASOURCE_USERNAME=SYSDBA
  - SPRING_DATASOURCE_PASSWORD=SYSDBA
```

### 达梦数据库配置

```yaml
environment:
  - DM_DATABASE=techblog
  - DM_INIT_PASSWORD=SYSDBA
  - DM_INIT_PORT=5236
```

## 故障排查

### 数据库连接失败

1. 检查数据库是否启动：`docker-compose -f docker-compose-full.yml ps dm8`
2. 查看数据库日志：`docker-compose -f docker-compose-full.yml logs dm8`
3. 等待数据库完全启动（约60秒）

### 后端无法连接数据库

1. 检查后端是否启动：`docker-compose -f docker-compose-full.yml ps techblog-backend`
2. 查看后端日志：`docker-compose -f docker-compose-full.yml logs techblog-backend`
3. 确认数据库健康检查通过

### 重置数据库

删除数据卷并重新启动：

```bash
docker-compose -f docker-compose-full.yml down -v
docker-compose -f docker-compose-full.yml up -d
```

## 常用命令

```bash
# 重新构建并启动
docker-compose -f docker-compose-full.yml up -d --build

# 进入数据库容器
docker exec -it dm8 bash

# 进入后端容器
docker exec -it techblog-backend sh

# 查看容器资源使用
docker stats dm8 techblog-backend
```

## API测试

### 使用curl测试

```bash
# 测试后端健康状态
curl http://localhost:8080/actuator/health

# 获取所有文章
curl http://localhost:8080/api/articles

# 创建新文章
curl -X POST http://localhost:8080/api/articles \
  -H "Content-Type: application/json" \
  -d '{
    "title": "测试文章",
    "content": "这是一篇测试文章",
    "category": {"name": "技术"}
  }'
```

### 使用Postman测试

导入以下API端点进行测试：
- `GET http://localhost:8080/api/articles`
- `GET http://localhost:8080/api/articles/{id}`
- `POST http://localhost:8080/api/articles`
- `PUT http://localhost:8080/api/articles/{id}`
- `DELETE http://localhost:8080/api/articles/{id}`
- `GET http://localhost:8080/api/categories`
- `POST http://localhost:8080/api/categories`
- `GET http://localhost:8080/api/comments`
- `POST http://localhost:8080/api/comments`
