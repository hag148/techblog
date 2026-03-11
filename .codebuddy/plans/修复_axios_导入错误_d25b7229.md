---
name: 修复 axios 导入错误
overview: 安装 axios 依赖包以解决 tagService.ts 中的导入错误
todos:
  - id: fix-tag-service-imports
    content: 修改 tagService.ts，移除 axios 导入，改用 apiClient
    status: completed
---

## 用户需求

修复 Vite 报错：Failed to resolve import "axios" from "src/services/tagService.ts"

## 问题分析

- `tagService.ts` 使用 `import axios from "axios"` 进行 HTTP 请求
- `package.json` 中未安装 axios 依赖
- 项目中其他服务（`articleService.ts`、`categoryService.ts`）都使用统一的 `apiClient.ts`（基于原生 fetch API）
- 需要修复依赖问题，保持项目架构一致性

## 功能描述

修改 tagService.ts，将 axios 调用替换为项目已有的 apiClient，确保 HTTP 请求功能正常工作。

## 视觉效果

修复后，前端应用可以正常加载标签数据，文章表单中的标签选择功能正常使用，不再出现 Vite 导入错误。

## 技术方案

### 技术栈

- Vue 3 + TypeScript
- 原生 fetch API（通过 apiClient 封装）
- 不引入额外依赖

### 实现策略

1. **保持架构一致性**：项目中已有统一的 `apiClient.ts`，所有服务都使用它进行 HTTP 请求
2. **移除 axios 依赖**：不需要安装 axios，避免不必要的依赖
3. **修改 tagService.ts**：

- 移除 `import axios from "axios"` 导入
- 添加 `import apiClient from './apiClient'` 导入
- 将所有 axios 调用改为 apiClient 调用

### 关键修改点

- `getAllTags`: `axios.get()` → `apiClient.get()`
- `createTag`: `axios.post()` → `apiClient.post()`
- `searchTags`: `axios.get()` → `apiClient.get()`
- `getTagById`: `axios.get()` → `apiClient.get()`
- `getTagByName`: `axios.get()` → `apiClient.get()`

### 性能和可靠性

- 使用项目统一的 apiClient，与现有代码模式一致
- 原生 fetch API 性能良好，无需额外依赖
- 保持错误处理和类型安全

### 避免技术债务

- 不引入 axios，保持项目轻量级
- 复用现有架构，无需新增模式
- 代码风格与其他服务保持一致