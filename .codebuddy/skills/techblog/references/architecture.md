# TechBlog项目架构参考

## 后端架构

### 技术栈

- **框架**：Spring Boot 3.2.0
- **语言**：Java 21
- **ORM**：Spring Data JPA
- **数据库**：达梦数据库（兼容Oracle方言）
- **工具**：Lombok

### 分层架构

```
Controller层 (REST API)
    ↓
Service层 (业务逻辑)
    ↓
Repository层 (数据访问)
    ↓
Database (达梦数据库)
```

### 核心模块

#### 1. Controller层

处理HTTP请求和响应，定义API端点。

**主要控制器**：
- `ArticleController` - 文章管理API
- `CategoryController` - 分类管理API
- `CommentController` - 评论管理API

#### 2. Service层

实现业务逻辑，处理事务。

**主要服务**：
- `ArticleService` - 文章业务逻辑
- `CategoryService` - 分类业务逻辑
- `CommentService` - 评论业务逻辑

#### 3. Repository层

数据访问接口，继承JpaRepository。

**主要仓库**：
- `ArticleRepository` - 文章数据访问
- `CategoryRepository` - 分类数据访问
- `CommentRepository` - 评论数据访问

#### 4. Entity层

JPA实体类，映射数据库表。

**主要实体**：
- `Article` - 文章实体
- `Category` - 分类实体
- `Comment` - 评论实体

### 关键配置

#### CORS配置

允许前端跨域访问后端API。

```java
@Configuration
public class CorsConfig {
    // 配置跨域规则
}
```

#### 全局异常处理

统一处理异常，返回标准错误响应。

```java
@RestControllerAdvice
public class GlobalExceptionHandler {
    // 异常处理方法
}
```

## 前端架构

### 技术栈

- **框架**：Vue 3
- **语言**：TypeScript
- **构建工具**：Vite
- **路由**：Vue Router 4
- **编辑器**：md-editor-v3

### 目录结构

```
frontend/
├── src/
│   ├── components/    # 可复用组件
│   ├── views/         # 页面视图
│   ├── router/        # 路由配置
│   ├── api/           # API接口
│   ├── types/         # TypeScript类型
│   └── utils/         # 工具函数
├── public/            # 静态资源
└── index.html         # HTML入口
```

### 核心功能

#### 1. 路由管理

定义应用路由，包括：
- 首页
- 文章列表
- 文章详情
- 分类管理
- 评论管理

#### 2. API集成

调用后端REST API，处理数据获取和提交。

#### 3. 组件化

将UI拆分为可复用组件：
- 文章卡片组件
- 分类标签组件
- 评论列表组件

### 状态管理

使用Vue 3 Composition API进行状态管理。

## 数据库设计

### ER图

```
Category (1) ---- (N) Article
    |                        |
    | (1)                    | (N)
    |                        |
Tag ------------------------ Article
    | (N)                    | (N)
    |                        |
    | (1)                    | (N)
    |                        |
Comment --------------------- Article
```

### 主要表结构

#### Articles表

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| title | VARCHAR | 文章标题 |
| content | TEXT | 文章内容 |
| summary | VARCHAR | 文章摘要 |
| category_id | BIGINT | 分类ID |
| status | VARCHAR | 发布状态 |
| created_at | TIMESTAMP | 创建时间 |
| updated_at | TIMESTAMP | 更新时间 |

#### Categories表

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| name | VARCHAR | 分类名称 |
| description | VARCHAR | 分类描述 |
| created_at | TIMESTAMP | 创建时间 |

#### Tags表

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| name | VARCHAR | 标签名称 |
| created_at | TIMESTAMP | 创建时间 |

#### Comments表

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| author | VARCHAR | 评论作者 |
| content | TEXT | 评论内容 |
| article_id | BIGINT | 文章ID |
| parent_id | BIGINT | 父评论ID（支持回复） |
| status | VARCHAR | 审核状态 |
| created_at | TIMESTAMP | 创建时间 |
| updated_at | TIMESTAMP | 更新时间 |

#### Article_Tags关联表

| 字段 | 类型 | 说明 |
|------|------|------|
| article_id | BIGINT | 文章ID |
| tag_id | BIGINT | 标签ID |

## API设计规范

### RESTful风格

- GET - 获取资源
- POST - 创建资源
- PUT - 更新资源
- DELETE - 删除资源

### 响应格式

成功响应：
```json
{
  "code": 200,
  "message": "success",
  "data": { ... }
}
```

错误响应：
```json
{
  "code": 400,
  "message": "错误信息",
  "data": null
}
```

## 性能优化

### 后端优化

1. 使用JPA二级缓存
2. 优化SQL查询（避免N+1问题）
3. 使用连接池（HikariCP）
4. 分页查询

### 前端优化

1. 路由懒加载
2. 组件按需加载
3. 虚拟滚动（长列表）
4. 图片懒加载

## 安全设计

### 后端安全

1. 输入验证（@Valid）
2. SQL注入防护（JPA）
3. CORS配置
4. 异常处理

### 前端安全

1. XSS防护
2. CSRF防护
3. 敏感信息加密
