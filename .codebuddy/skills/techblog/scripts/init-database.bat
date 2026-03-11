@echo off
REM TechBlog数据库初始化脚本 (Windows)

echo TechBlog数据库初始化脚本
echo =======================
echo.

REM 检查达梦数据库是否运行
echo 检查达梦数据库服务...
sc query DMServiceDM | find "RUNNING" >nul
if %errorlevel% neq 0 (
    echo 错误: 达梦数据库服务未运行
    echo 请先启动达梦数据库服务
    pause
    exit /b 1
)

REM 连接到数据库
echo 连接到达梦数据库...
echo 请输入数据库密码（默认: 123456）
set /p password=

dmserver -U SYSDBA -P %password% -S localhost:5236 <<EOF
-- 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS techblog;

-- 使用数据库
USE techblog;

-- 创建分类表
CREATE TABLE IF NOT EXISTS categories (
    id BIGINT IDENTITY PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    description VARCHAR(500),
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- 创建标签表
CREATE TABLE IF NOT EXISTS tags (
    id BIGINT IDENTITY PRIMARY KEY,
    name VARCHAR(50) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    UNIQUE(name)
);

-- 创建文章表
CREATE TABLE IF NOT EXISTS articles (
    id BIGINT IDENTITY PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    summary VARCHAR(500),
    category_id BIGINT,
    status VARCHAR(20) DEFAULT 'DRAFT',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id)
);

-- 创建评论表
CREATE TABLE IF NOT EXISTS comments (
    id BIGINT IDENTITY PRIMARY KEY,
    author VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    article_id BIGINT NOT NULL,
    parent_id BIGINT,
    status VARCHAR(20) DEFAULT 'PENDING',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (article_id) REFERENCES articles(id),
    FOREIGN KEY (parent_id) REFERENCES comments(id)
);

-- 创建文章标签关联表
CREATE TABLE IF NOT EXISTS article_tags (
    article_id BIGINT NOT NULL,
    tag_id BIGINT NOT NULL,
    PRIMARY KEY (article_id, tag_id),
    FOREIGN KEY (article_id) REFERENCES articles(id),
    FOREIGN KEY (tag_id) REFERENCES tags(id)
);

-- 创建索引
CREATE INDEX idx_articles_category ON articles(category_id);
CREATE INDEX idx_articles_status ON articles(status);
CREATE INDEX idx_articles_created_at ON articles(created_at DESC);
CREATE INDEX idx_comments_article ON comments(article_id);
CREATE INDEX idx_comments_parent ON comments(parent_id);

-- 插入默认分类
INSERT INTO categories (name, description) VALUES
('技术', '技术相关文章'),
('生活', '生活感悟'),
('随笔', '随笔记录')
ON CONFLICT (name) DO NOTHING;

-- 插入默认标签
INSERT INTO tags (name) VALUES
('Java', 'Spring Boot', 'Vue', '数据库', '前端', '后端', 'DevOps')
ON CONFLICT (name) DO NOTHING;

-- 创建视图：文章详情视图
CREATE OR REPLACE VIEW article_details AS
SELECT
    a.id,
    a.title,
    a.content,
    a.summary,
    a.status,
    a.created_at,
    a.updated_at,
    c.id as category_id,
    c.name as category_name,
    c.description as category_description,
    (SELECT COUNT(*) FROM comments WHERE article_id = a.id) as comment_count
FROM articles a
LEFT JOIN categories c ON a.category_id = c.id;

-- 创建视图：分类详情视图
CREATE OR REPLACE VIEW category_details AS
SELECT
    c.id,
    c.name,
    c.description,
    c.created_at,
    COUNT(a.id) as article_count
FROM categories c
LEFT JOIN articles a ON c.id = a.category_id
GROUP BY c.id, c.name, c.description, c.created_at;

-- 显示表结构
SELECT 'Categories' as table_name, * FROM information_schema.tables WHERE table_name = 'categories';
SELECT 'Tags' as table_name, * FROM information_schema.tables WHERE table_name = 'tags';
SELECT 'Articles' as table_name, * FROM information_schema.tables WHERE table_name = 'articles';
SELECT 'Comments' as table_name, * FROM information_schema.tables WHERE table_name = 'comments';
SELECT 'Article_Tags' as table_name, * FROM information_schema.tables WHERE table_name = 'article_tags';

SELECT '数据库初始化完成！' as message;
EOF

echo.
echo 数据库初始化完成！
pause
