---
name: 生成TechBlog技术博客项目完整文档
overview: 为TechBlog技术博客项目生成完整的项目文档，包含需求分析、项目设计、架构设计、接口文档、代码审查、安全分析等，覆盖面齐全，参照大公司标准。
todos:
  - id: create-docs-directory
    content: 创建docs目录结构
    status: completed
  - id: generate-overview-requirements
    content: 生成项目概述与需求分析文档
    status: completed
    dependencies:
      - create-docs-directory
  - id: generate-system-design
    content: 生成系统设计文档
    status: completed
    dependencies:
      - generate-overview-requirements
  - id: generate-architecture-design
    content: 生成架构设计文档
    status: completed
    dependencies:
      - generate-system-design
  - id: generate-database-design
    content: 生成数据库设计文档
    status: completed
    dependencies:
      - generate-architecture-design
  - id: generate-api-documentation
    content: 生成接口文档
    status: completed
    dependencies:
      - generate-database-design
  - id: generate-code-review
    content: 生成代码审查文档
    status: completed
    dependencies:
      - generate-api-documentation
  - id: generate-security-analysis
    content: 生成安全分析文档
    status: completed
    dependencies:
      - generate-code-review
  - id: generate-deployment-docs
    content: 生成部署与运维文档
    status: completed
    dependencies:
      - generate-security-analysis
---

## 产品概述

TechBlog是一个个人技术博客系统，包含前后端两部分：

- **后端**：Spring Boot 3.2.0 + Java 21 + 达梦数据库
- **前端**：Vue 3 + TypeScript + Vite

## 核心功能

1. **文章管理**：CRUD操作、批量删除、标签管理、按标签搜索
2. **分类管理**：CRUD操作、分类唯一性验证
3. **评论管理**：CRUD操作、评论与文章关联
4. **文章搜索**：关键词搜索、标签搜索
5. **Markdown编辑**：支持Markdown格式编辑和实时预览

## 技术特点

- 使用JPA进行ORM，达梦数据库兼容Oracle方言
- 使用Lombok简化实体类代码
- 使用事务管理（@Transactional）
- RESTful API设计
- 全局异常处理机制
- 前端TypeScript类型安全
- Vue 3 Composition API
- md-editor-v3 Markdown编辑器

## 需要生成的文档章节

1. 项目概述与需求分析
2. 系统设计
3. 架构设计
4. 数据库设计
5. 接口文档
6. 代码审查
7. 安全分析
8. 部署与运维

## 技术栈选择

### 后端技术栈

- **框架**：Spring Boot 3.2.0
- **语言**：Java 21
- **ORM**：Spring Data JPA
- **数据库**：达梦数据库（DM8）
- **数据库方言**：Oracle12cDialect（兼容Oracle）
- **工具库**：Lombok
- **构建工具**：Maven

### 前端技术栈

- **框架**：Vue 3.5.12
- **语言**：TypeScript 5.6.2
- **构建工具**：Vite 5.4.10
- **路由**：Vue Router 4.6.4
- **编辑器**：md-editor-v3 6.4.0
- **HTTP客户端**：原生fetch API

### 开发工具

- **IDE**：IntelliJ IDEA / VS Code
- **版本控制**：Git
- **数据库管理**：达梦数据库客户端

## 实现方案

### 文档生成策略

采用分层文档架构，从宏观到微观逐步深入：

1. **需求分析层**：项目背景、功能需求、用户故事、业务流程
2. **系统设计层**：功能模块设计、业务流程设计、数据流设计
3. **架构设计层**：整体架构、技术架构、部署架构、安全架构
4. **数据设计层**：ER图、表结构、索引设计、数据字典
5. **接口设计层**：RESTful API规范、请求/响应示例、错误码定义
6. **代码审查层**：代码规范、最佳实践、潜在问题分析
7. **安全分析层**：安全威胁、防护措施、合规性检查
8. **运维部署层**：环境配置、部署流程、监控维护

### 文档组织结构

```
docs/
├── 01-项目概述与需求分析.md
├── 02-系统设计.md
├── 03-架构设计.md
├── 04-数据库设计.md
├── 05-接口文档.md
├── 06-代码审查.md
├── 07-安全分析.md
└── 08-部署与运维.md
```

### 文档编写标准

- 采用Markdown格式
- 使用Mermaid图表展示流程和架构
- 包含代码示例和配置示例
- 提供截图和界面展示
- 遵循企业级文档规范

## 关键技术决策

### 1. 达梦数据库选择

- **原因**：国产数据库，符合信创要求
- **兼容性**：使用Oracle方言，降低迁移成本
- **性能**：良好的查询性能和事务支持

### 2. Spring Data JPA

- **原因**：简化ORM操作，提高开发效率
- **特性**：自动生成SQL，支持复杂查询
- **事务管理**：声明式事务，简化事务代码

### 3. Vue 3 Composition API

- **原因**：更好的TypeScript支持，代码组织更清晰
- **特性**：组合式API，逻辑复用性强
- **性能**：更好的性能和更小的包体积

### 4. md-editor-v3

- **原因**：功能完善的Markdown编辑器
- **特性**：支持实时预览、代码高亮、表格等
- **兼容性**：Vue 3原生支持

## 性能优化

### 数据库层面

- 使用索引优化查询性能
- 采用JPA的LAZY加载减少数据加载量
- 事务粒度控制在最小范围

### API层面

- 使用分页查询减少单次数据量
- 响应数据压缩
- 缓存常用数据

### 前端层面

- 组件懒加载
- 虚拟滚动优化长列表
- 图片懒加载

## 可维护性设计

### 代码组织

- 后端采用分层架构（Controller-Service-Repository）
- 前端采用模块化组织（View-Component-Service）
- 统一的异常处理机制

### 日志记录

- 使用SLF4J + Logback
- 分级日志记录（DEBUG/INFO/WARN/ERROR）
- 敏感信息脱敏

### 错误处理

- 全局异常处理器
- 统一错误响应格式
- 详细的错误信息

## 安全考虑

### 数据安全

- 敏感信息加密存储
- SQL注入防护（JPA参数化查询）
- XSS攻击防护（前端转义）

### 接口安全

- CORS跨域配置
- 请求参数验证
- CSRF防护

### 权限控制

- 基于角色的访问控制（RBAC）
- 接口权限验证
- 数据隔离

## 测试策略

### 单元测试

- 后端Service层单元测试
- 前端组件单元测试
- 使用JUnit和Vitest

### 集成测试

- API接口测试
- 数据库集成测试
- 使用Postman和Spring Boot Test

### 端到端测试

- 关键业务流程测试
- 用户交互测试
- 使用Cypress

## 文档质量保证

### 文档评审

- 技术负责人评审
- 代码审查同步更新文档
- 定期文档维护

### 文档版本控制

- 文档纳入Git版本控制
- 版本号管理
- 变更日志记录

### 文档可读性

- 使用清晰的标题结构
- 适当的图表和示例
- 简洁明了的语言
- 代码示例完整可运行

## Agent Extensions

### SubAgent: code-explorer

- **Purpose**: 探索项目代码结构，分析代码实现细节
- **Expected outcome**: 提供详细的代码分析报告，包括架构、模块、关键实现等