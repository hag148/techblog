# TechBlog API接口参考

## 文章接口

### 1. 获取所有文章

**请求**：
```
GET /api/articles
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "title": "文章标题",
      "summary": "文章摘要",
      "category": {
        "id": 1,
        "name": "分类名称"
      },
      "tags": [
        {
          "id": 1,
          "name": "标签名称"
        }
      ],
      "status": "PUBLISHED",
      "createdAt": "2024-01-01T00:00:00",
      "updatedAt": "2024-01-01T00:00:00"
    }
  ]
}
```

### 2. 获取指定文章

**请求**：
```
GET /api/articles/{id}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "title": "文章标题",
    "content": "文章内容",
    "summary": "文章摘要",
    "category": {
      "id": 1,
      "name": "分类名称"
    },
    "tags": [
      {
        "id": 1,
        "name": "标签名称"
      }
    ],
    "status": "PUBLISHED",
    "createdAt": "2024-01-01T00:00:00",
    "updatedAt": "2024-01-01T00:00:00"
  }
}
```

### 3. 创建文章

**请求**：
```
POST /api/articles
Content-Type: application/json

{
  "title": "文章标题",
  "content": "文章内容",
  "summary": "文章摘要",
  "categoryId": 1,
  "tagIds": [1, 2, 3]
}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 2,
    "title": "文章标题",
    "content": "文章内容",
    "summary": "文章摘要",
    "categoryId": 1,
    "tagIds": [1, 2, 3],
    "status": "DRAFT",
    "createdAt": "2024-01-01T00:00:00",
    "updatedAt": "2024-01-01T00:00:00"
  }
}
```

### 4. 更新文章

**请求**：
```
PUT /api/articles/{id}
Content-Type: application/json

{
  "title": "更新后的标题",
  "content": "更新后的内容",
  "summary": "更新后的摘要",
  "categoryId": 2,
  "tagIds": [1, 2]
}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "title": "更新后的标题",
    "content": "更新后的内容",
    "summary": "更新后的摘要",
    "categoryId": 2,
    "tagIds": [1, 2],
    "status": "PUBLISHED",
    "createdAt": "2024-01-01T00:00:00",
    "updatedAt": "2024-01-02T00:00:00"
  }
}
```

### 5. 删除文章

**请求**：
```
DELETE /api/articles/{id}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": null
}
```

### 6. 搜索文章

**请求**：
```
GET /api/articles/search?keyword=关键词
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "title": "文章标题",
      "summary": "文章摘要",
      "status": "PUBLISHED",
      "createdAt": "2024-01-01T00:00:00"
    }
  ]
}
```

### 7. 按分类获取文章

**请求**：
```
GET /api/articles/category/{categoryId}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "title": "文章标题",
      "summary": "文章摘要",
      "status": "PUBLISHED",
      "createdAt": "2024-01-01T00:00:00"
    }
  ]
}
```

## 分类接口

### 1. 获取所有分类

**请求**：
```
GET /api/categories
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "name": "技术",
      "description": "技术相关文章",
      "articleCount": 10,
      "createdAt": "2024-01-01T00:00:00"
    }
  ]
}
```

### 2. 获取指定分类

**请求**：
```
GET /api/categories/{id}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "name": "技术",
    "description": "技术相关文章",
    "articleCount": 10,
    "createdAt": "2024-01-01T00:00:00"
  }
}
```

### 3. 创建分类

**请求**：
```
POST /api/categories
Content-Type: application/json

{
  "name": "技术",
  "description": "技术相关文章"
}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 2,
    "name": "技术",
    "description": "技术相关文章",
    "createdAt": "2024-01-01T00:00:00"
  }
}
```

### 4. 更新分类

**请求**：
```
PUT /api/categories/{id}
Content-Type: application/json

{
  "name": "技术博客",
  "description": "技术博客文章"
}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "name": "技术博客",
    "description": "技术博客文章",
    "createdAt": "2024-01-01T00:00:00"
  }
}
```

### 5. 删除分类

**请求**：
```
DELETE /api/categories/{id}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": null
}
```

## 标签接口

### 1. 获取所有标签

**请求**：
```
GET /api/tags
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "name": "Java",
      "articleCount": 5,
      "createdAt": "2024-01-01T00:00:00"
    }
  ]
}
```

### 2. 创建标签

**请求**：
```
POST /api/tags
Content-Type: application/json

{
  "name": "Spring Boot"
}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 2,
    "name": "Spring Boot",
    "createdAt": "2024-01-01T00:00:00"
  }
}
```

## 评论接口

### 1. 获取所有评论

**请求**：
```
GET /api/comments
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "author": "张三",
      "content": "评论内容",
      "articleId": 1,
      "parentId": null,
      "status": "APPROVED",
      "createdAt": "2024-01-01T00:00:00",
      "updatedAt": "2024-01-01T00:00:00"
    }
  ]
}
```

### 2. 获取指定文章的评论

**请求**：
```
GET /api/comments/article/{articleId}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": [
    {
      "id": 1,
      "author": "张三",
      "content": "评论内容",
      "parentId": null,
      "status": "APPROVED",
      "createdAt": "2024-01-01T00:00:00"
    }
  ]
}
```

### 3. 创建评论

**请求**：
```
POST /api/comments
Content-Type: application/json

{
  "author": "李四",
  "content": "评论内容",
  "articleId": 1,
  "parentId": null
}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 2,
    "author": "李四",
    "content": "评论内容",
    "articleId": 1,
    "parentId": null,
    "status": "PENDING",
    "createdAt": "2024-01-01T00:00:00"
  }
}
```

### 4. 回复评论

**请求**：
```
POST /api/comments/{id}/reply
Content-Type: application/json

{
  "author": "王五",
  "content": "回复内容",
  "articleId": 1,
  "parentId": 1
}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 3,
    "author": "王五",
    "content": "回复内容",
    "articleId": 1,
    "parentId": 1,
    "status": "PENDING",
    "createdAt": "2024-01-01T00:00:00"
  }
}
```

### 5. 更新评论

**请求**：
```
PUT /api/comments/{id}
Content-Type: application/json

{
  "content": "更新后的评论内容"
}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": {
    "id": 1,
    "author": "张三",
    "content": "更新后的评论内容",
    "articleId": 1,
    "parentId": null,
    "status": "APPROVED",
    "createdAt": "2024-01-01T00:00:00",
    "updatedAt": "2024-01-02T00:00:00"
  }
}
```

### 6. 删除评论

**请求**：
```
DELETE /api/comments/{id}
```

**响应**：
```json
{
  "code": 200,
  "message": "success",
  "data": null
}
```

## 错误码

| 错误码 | 说明 |
|--------|------|
| 200 | 成功 |
| 400 | 请求参数错误 |
| 401 | 未授权 |
| 403 | 禁止访问 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

## 通用说明

### 请求头

```
Content-Type: application/json
Authorization: Bearer <token> (需要认证时)
```

### 分页参数

```
?page=1&size=10&sort=createdAt,desc
```

### 过滤参数

```
?status=PUBLISHED&categoryId=1&tagIds=1,2
```
