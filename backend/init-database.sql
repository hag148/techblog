-- 创建数据库
CREATE DATABASE techblog;

-- 使用数据库
USE techblog;

-- 创建分类表
CREATE TABLE categories (
    id BIGINT PRIMARY KEY,
    name VARCHAR(100) NOT NULL UNIQUE,
    created_at TIMESTAMP DEFAULT SYSDATE
);

-- 创建序列
CREATE SEQUENCE category_seq START WITH 1 INCREMENT BY 1;

-- 创建触发器
CREATE OR REPLACE TRIGGER category_trigger
BEFORE INSERT ON categories
FOR EACH ROW
BEGIN
    IF :NEW.id IS NULL THEN
        SELECT category_seq.NEXTVAL INTO :NEW.id FROM DUAL;
    END IF;
END;

-- 创建文章表
CREATE TABLE articles (
    id BIGINT PRIMARY KEY,
    title VARCHAR(200) NOT NULL,
    content TEXT NOT NULL,
    category_id BIGINT,
    created_at TIMESTAMP DEFAULT SYSDATE,
    updated_at TIMESTAMP,
    FOREIGN KEY (category_id) REFERENCES categories(id) ON DELETE SET NULL
);

-- 创建文章序列
CREATE SEQUENCE article_seq START WITH 1 INCREMENT BY 1;

-- 创建文章触发器
CREATE OR REPLACE TRIGGER article_trigger
BEFORE INSERT ON articles
FOR EACH ROW
BEGIN
    IF :NEW.id IS NULL THEN
        SELECT article_seq.NEXTVAL INTO :NEW.id FROM DUAL;
    END IF;
END;

-- 创建评论表
CREATE TABLE comments (
    id BIGINT PRIMARY KEY,
    author VARCHAR(100) NOT NULL,
    content TEXT NOT NULL,
    article_id BIGINT,
    created_at TIMESTAMP DEFAULT SYSDATE,
    FOREIGN KEY (article_id) REFERENCES articles(id) ON DELETE CASCADE
);

-- 创建评论序列
CREATE SEQUENCE comment_seq START WITH 1 INCREMENT BY 1;

-- 创建评论触发器
CREATE OR REPLACE TRIGGER comment_trigger
BEFORE INSERT ON comments
FOR EACH ROW
BEGIN
    IF :NEW.id IS NULL THEN
        SELECT comment_seq.NEXTVAL INTO :NEW.id FROM DUAL;
    END IF;
END;

-- 插入初始分类数据
INSERT INTO categories (name) VALUES ('技术');
INSERT INTO categories (name) VALUES ('生活');
INSERT INTO categories (name) VALUES ('学习');
INSERT INTO categories (name) VALUES ('编程');
INSERT INTO categories (name) VALUES ('数据库');
