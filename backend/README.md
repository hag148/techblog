# TechBlog Backend

个人技术博客后端服务，基于Spring Boot 3.2.0和达梦数据库。

## 技术栈

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- 达梦数据库 (DM Database)
- Lombok

## 项目结构

```
backend/
├── src/main/java/com/techblog/backend/
│   ├── controller/      # 控制器层
│   │   ├── ArticleController.java
│   │   ├── CategoryController.java
│   │   └── CommentController.java
│   ├── entity/          # 实体类
│   │   ├── Article.java
│   │   ├── Category.java
│   │   └── Comment.java
│   ├── repository/      # 数据访问层
│   │   ├── ArticleRepository.java
│   │   ├── CategoryRepository.java
│   │   └── CommentRepository.java
│   ├── service/         # 服务层
│   │   ├── ArticleService.java
│   │   ├── CategoryService.java
│   │   └── CommentService.java
│   ├── config/          # 配置类
│   │   └── CorsConfig.java
│   ├── exception/       # 异常处理
│   │   └── GlobalExceptionHandler.java
│   └── TechBlogApplication.java
├── src/main/resources/
│   └── application.yml
└── pom.xml
```

## 数据库配置

在 `application.yml` 中配置达梦数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:dm://localhost:5236
    username: SYSDBA
    password: SYSDBA
```

## 运行项目

### 使用Maven

```bash
cd backend
mvn clean install
mvn spring-boot:run
```

### 使用IDE

直接运行 `TechBlogApplication.java` 中的 main 方法。

## API接口

### 文章接口

- `GET /api/articles` - 获取所有文章
- `GET /api/articles/{id}` - 获取指定文章
- `POST /api/articles` - 创建新文章
- `PUT /api/articles/{id}` - 更新文章
- `DELETE /api/articles/{id}` - 删除文章
- `GET /api/articles/search?keyword=xxx` - 搜索文章
- `GET /api/articles/category/{categoryId}` - 按分类获取文章

### 分类接口

- `GET /api/categories` - 获取所有分类
- `GET /api/categories/{id}` - 获取指定分类
- `POST /api/categories` - 创建新分类
- `PUT /api/categories/{id}` - 更新分类
- `DELETE /api/categories/{id}` - 删除分类

### 评论接口

- `GET /api/comments` - 获取所有评论
- `GET /api/comments/{id}` - 获取指定评论
- `POST /api/comments` - 创建新评论
- `PUT /api/comments/{id}` - 更新评论
- `DELETE /api/comments/{id}` - 删除评论
- `GET /api/comments/article/{articleId}` - 获取指定文章的评论

## 数据库表结构

### articles 表

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| title | VARCHAR | 文章标题 |
| content | TEXT | 文章内容 |
| category_id | BIGINT | 分类ID |
| created_at | TIMESTAMP | 创建时间 |
| updated_at | TIMESTAMP | 更新时间 |

### categories 表

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| name | VARCHAR | 分类名称 |
| created_at | TIMESTAMP | 创建时间 |

### comments 表

| 字段 | 类型 | 说明 |
|------|------|------|
| id | BIGINT | 主键 |
| author | VARCHAR | 评论作者 |
| content | TEXT | 评论内容 |
| article_id | BIGINT | 文章ID |
| created_at | TIMESTAMP | 创建时间 |
