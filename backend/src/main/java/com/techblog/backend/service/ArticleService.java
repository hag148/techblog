package com.techblog.backend.service;

import com.techblog.backend.entity.Article;
import com.techblog.backend.entity.Category;
import com.techblog.backend.entity.Tag;
import com.techblog.backend.repository.ArticleRepository;
import com.techblog.backend.repository.CategoryRepository;
import com.techblog.backend.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
@Transactional
public class ArticleService {
    @Autowired
    private ArticleRepository articleRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private TagRepository tagRepository;

    public List<Article> getAllArticles() {
        List<Article> articles = articleRepository.findAllByOrderByCreatedAtDesc();
        // 填充 categoryName
        for (Article article : articles) {
            if (article.getCategory() != null) {
                article.setCategoryName(article.getCategory().getName());
            }
        }
        return articles;
    }

    public Article getArticleById(Long id) {
        Article article = articleRepository.findById(id).orElse(null);
        if (article != null && article.getCategory() != null) {
            article.setCategoryName(article.getCategory().getName());
        }
        return article;
    }

    public Article createArticle(Article article) {
        // 处理标签关联
        if (article.getTags() != null && !article.getTags().isEmpty()) {
            Set<Tag> tags = article.getTags();
            article.setTags(tags);
        }
        return articleRepository.save(article);
    }

    public Article updateArticle(Long id, Article articleDetails) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found"));

        article.setTitle(articleDetails.getTitle());
        article.setContent(articleDetails.getContent());
        article.setCategory(articleDetails.getCategory());

        // 处理标签关联
        if (articleDetails.getTags() != null) {
            article.setTags(articleDetails.getTags());
        }

        return articleRepository.save(article);
    }

    public void deleteArticle(Long id) {
        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Article not found"));
        articleRepository.delete(article);
    }

    public List<Article> searchArticles(String keyword) {
        System.out.println("Searching for keyword: " + keyword);
        List<Article> articles = articleRepository.searchByTitleOrContent(keyword);
        System.out.println("Found " + articles.size() + " articles");
        // 填充 categoryName
        for (Article article : articles) {
            if (article.getCategory() != null) {
                article.setCategoryName(article.getCategory().getName());
            }
        }
        return articles;
    }

    public List<Article> getArticlesByCategory(Long categoryId) {
        List<Article> articles = articleRepository.findByCategory_Id(categoryId);
        // 填充 categoryName
        for (Article article : articles) {
            if (article.getCategory() != null) {
                article.setCategoryName(article.getCategory().getName());
            }
        }
        return articles;
    }

    public void batchDeleteArticles(List<Long> articleIds) {
        for (Long id : articleIds) {
            Article article = articleRepository.findById(id)
                    .orElseThrow(() -> new RuntimeException("Article not found"));
            articleRepository.delete(article);
        }
    }

    public List<Article> getArticlesByTag(Long tagId) {
        return articleRepository.findByTags_Id(tagId);
    }

    public List<Article> searchArticlesByTagName(String tagName) {
        List<Article> articles = new ArrayList<>();
        List<Tag> tags = tagRepository.findByNameContainingIgnoreCase(tagName);

        for (Tag tag : tags) {
            articles.addAll(getArticlesByTag(tag.getId()));
        }

        return articles;
    }

    public void initTestData() {
        // 获取所有分类
        List<Category> categories = categoryRepository.findAll();
        if (categories.isEmpty()) {
            throw new RuntimeException("没有找到任何分类，请先初始化分类数据");
        }

        // 创建测试文章数据
        List<Article> testArticles = Arrays.asList(
                createTestArticle("Spring Boot入门指南", "Spring Boot是Java开发中非常流行的框架，本文将详细介绍Spring Boot的核心概念和使用方法。从环境搭建到实际开发，帮助你快速上手。", categories),
                createTestArticle("Vue.js实战教程", "Vue.js是一款渐进式JavaScript框架，本文通过实际案例教你如何构建现代化的Web应用。涵盖组件化开发、状态管理、路由等内容。", categories),
                createTestArticle("数据库优化技巧", "数据库性能优化是后端开发中的重要环节，本文分享了一些实用的优化技巧，包括索引优化、查询优化、缓存策略等。", categories),
                createTestArticle("Docker容器化部署", "Docker已经成为现代应用部署的标准工具，本文详细介绍Docker的基本概念、常用命令以及如何使用Docker Compose进行多容器编排。", categories),
                createTestArticle("RESTful API设计最佳实践", "设计一个优秀的RESTful API是后端开发的关键，本文分享API设计的最佳实践，包括资源命名、HTTP方法使用、状态码规范等。", categories),
                createTestArticle("微服务架构实践", "微服务架构是大型应用的首选架构模式，本文介绍微服务的设计原则、服务拆分策略、通信方式以及常见的技术栈选型。", categories)
        );

        // 保存所有测试文章
        for (Article article : testArticles) {
            articleRepository.save(article);
        }
    }

    private Article createTestArticle(String title, String content, List<Category> categories) {
        Article article = new Article();
        article.setTitle(title);
        article.setContent(content);

        // 随机关联一个分类
        if (!categories.isEmpty()) {
            Category randomCategory = categories.get((int) (Math.random() * categories.size()));
            article.setCategory(randomCategory);
        }

        return article;
    }
}
