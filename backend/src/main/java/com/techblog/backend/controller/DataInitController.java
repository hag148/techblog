package com.techblog.backend.controller;

import com.techblog.backend.entity.Article;
import com.techblog.backend.entity.Category;
import com.techblog.backend.service.ArticleService;
import com.techblog.backend.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/init")
public class DataInitController {
    @Autowired
    private CategoryService categoryService;

    @Autowired
    private ArticleService articleService;

    @PostMapping("/test-data")
    public ResponseEntity<String> initTestData() {
        try {
            // 初始化分类
            List<Category> categories = new ArrayList<>();
            Category techCategory = new Category();
            techCategory.setName("技术");
            categoryService.createCategory(techCategory);
            categories.add(techCategory);

            Category lifeCategory = new Category();
            lifeCategory.setName("生活");
            categoryService.createCategory(lifeCategory);
            categories.add(lifeCategory);

            Category studyCategory = new Category();
            studyCategory.setName("学习");
            categoryService.createCategory(studyCategory);
            categories.add(studyCategory);

            Category programmingCategory = new Category();
            programmingCategory.setName("编程");
            categoryService.createCategory(programmingCategory);
            categories.add(programmingCategory);

            Category databaseCategory = new Category();
            databaseCategory.setName("数据库");
            categoryService.createCategory(databaseCategory);
            categories.add(databaseCategory);

            // 初始化文章
            List<Article> articles = new ArrayList<>();

            Article article1 = new Article();
            article1.setTitle("Vue 3.0 学习指南：从入门到精通");
            article1.setContent("Vue 3.0 是 Vue.js 的重大更新版本，带来了许多激动人心的新特性。本文将带你深入了解 Vue 3.0 的核心概念和最佳实践。\n\n## 核心特性\n\n1. **Composition API**：提供了更灵活的代码组织方式\n2. **响应式系统**：基于 Proxy 的响应式系统，性能更优\n3. **TypeScript 支持**：更好的类型推断和类型检查\n\n## 安装和配置\n\n```bash\nnpm create vue@latest my-vue-app\n```\n\n## 开始使用\n\n在 Vue 3 中，你可以使用组合式函数来组织逻辑：\n\n```javascript\nimport { ref, computed } from 'vue'\n\nexport default {\n  setup() {\n    const count = ref(0)\n    const doubled = computed(() => count.value * 2)\n    return { count, doubled }\n  }\n}\n```\n\nVue 3 的学习曲线相对平缓，但需要一定的基础知识。建议先掌握 Vue 2 的基础知识，再逐步学习 Vue 3 的新特性。");
            article1.setCategory(techCategory);
            articles.add(article1);

            Article article2 = new Article();
            article2.setTitle("Spring Boot 3.x 新特性详解");
            article2.setContent("Spring Boot 3.x 是 Spring 框架的最新版本，带来了许多重要的改进和新功能。\n\n## 主要更新\n\n1. **Jakarta EE 支持**：从 Java EE 迁移到 Jakarta EE\n2. **AOT 编译**：支持提前编译，提升启动性能\n3. **新的内置服务器**：支持独立的 Tomcat、Jetty 和 Undertow\n\n## 配置示例\n\n```yaml\nspring:\n  application:\n    name: techblog\n  datasource:\n    url: jdbc:dm://localhost:5236\n    username: SYSDBA\n    password: 123456\n```\n\nSpring Boot 简化了 Spring 应用的配置和部署，是现代 Java 开发的首选框架。");
            article2.setCategory(techCategory);
            articles.add(article2);

            Article article3 = new Article();
            article3.setTitle("达梦数据库入门教程");
            article3.setContent("达梦数据库是中国自主研发的关系型数据库管理系统，具有完全自主知识产权。\n\n## 安装配置\n\n1. 下载达梦数据库安装包\n2. 运行安装程序\n3. 配置数据库服务\n\n## 基本操作\n\n```sql\n-- 创建数据库\nCREATE DATABASE techblog;\n\n-- 使用数据库\nUSE techblog;\n\n-- 创建表\nCREATE TABLE articles (\n    id BIGINT PRIMARY KEY,\n    title VARCHAR(200) NOT NULL,\n    content TEXT NOT NULL\n);\n```\n\n达梦数据库在 Oracle 兼容性方面表现优秀，是国产数据库的优秀代表。");
            article3.setCategory(databaseCategory);
            articles.add(article3);

            Article article4 = new Article();
            article4.setTitle("如何高效学习编程");
            article4.setContent("编程是一门需要持续学习的技能，掌握正确的学习方法可以事半功倍。\n\n## 学习建议\n\n1. **循序渐进**：从基础语法开始，逐步深入\n2. **动手实践**：多写代码，多做项目\n3. **参与开源**：阅读优秀代码，参与社区贡献\n\n## 学习资源\n\n- **在线课程**：慕课网、极客时间\n- **技术博客**：掘金、知乎技术版块\n- **开源项目**：GitHub、Gitee\n\n记住，编程最重要的是持续练习和不断学习新知识。");
            article4.setCategory(studyCategory);
            articles.add(article4);

            Article article5 = new Article();
            article5.setTitle("Vue 3 Composition API 最佳实践");
            article5.setContent("Composition API 是 Vue 3 的核心特性之一，提供了更灵活的代码组织方式。\n\n## 基本用法\n\n```javascript\nimport { ref, computed, onMounted } from 'vue'\n\nexport default {\n  setup() {\n    const count = ref(0)\n    const message = ref('Hello Vue 3!')\n\n    const doubleCount = computed(() => count.value * 2)\n\n    onMounted(() => {\n      console.log('组件已挂载')\n    })\n\n    return { count, message, doubleCount }\n  }\n}\n```\n\n## 优势\n\n1. **逻辑复用**：更容易提取和复用逻辑\n2. **类型推断**：更好的 TypeScript 支持\n3. **代码组织**：按功能组织代码，而不是按选项组织\n\nComposition API 让代码更加清晰和易于维护。");
            article5.setCategory(programmingCategory);
            articles.add(article5);

            // 保存所有文章
            for (Article article : articles) {
                articleService.createArticle(article);
            }

            return ResponseEntity.ok("测试数据初始化成功！创建了 " + categories.size() + " 个分类和 " + articles.size() + " 篇文章。");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("初始化失败：" + e.getMessage());
        }
    }
}