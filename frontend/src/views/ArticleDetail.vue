<template>
  <div class="article-detail-page">
    <div class="container">
      <button @click="goBack" class="back-button">
        <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
          <line x1="19" y1="12" x2="5" y2="12"></line>
          <polyline points="12 19 5 12 12 5"></polyline>
        </svg>
        返回
      </button>

      <div v-if="loading" class="loading-container">
        <div class="spinner"></div>
        <p>加载中...</p>
      </div>

      <div v-else-if="article" class="article-content">
        <div class="article-header">
          <h1 class="article-title">{{ article.title }}</h1>
          <div class="article-meta">
            <span v-if="article.categoryName" class="category-tag">{{ article.categoryName }}</span>
            <span class="publish-time">{{ formatDate(article.createdAt) }}</span>
          </div>
        </div>

        <div class="article-actions-bar">
          <button @click="editArticle" class="action-button edit-btn">
            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"></path>
              <path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"></path>
            </svg>
            编辑
          </button>
          <button @click="deleteArticle" class="action-button delete-btn">
            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <polyline points="3 6 5 6 21 6"></polyline>
              <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
            </svg>
            删除
          </button>
        </div>

        <div class="article-body">
          <div class="content-text" v-html="formatContent(article.content)"></div>
        </div>

        <div class="article-footer">
          <button class="action-button">
            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <path d="M21 11.5a8.38 8.38 0 0 1-.9 3.8 8.5 8.5 0 0 1-7.6 4.7 8.38 8.38 0 0 1-3.8-.9L3 21l1.9-5.7a8.38 8.38 0 0 1-.9-3.8 8.5 8.5 0 0 1 4.7-7.6 8.38 8.38 0 0 1 3.8-.9h.5a8.48 8.48 0 0 1 8 8v.5z"></path>
            </svg>
            评论
          </button>
          <button class="action-button">
            <svg xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <path d="M4 12v8a2 2 0 0 0 2 2h12a2 2 0 0 0 2-2v-8"></path>
              <polyline points="16 6 12 2 8 6"></polyline>
              <line x1="12" y1="2" x2="12" y2="15"></line>
            </svg>
            分享
          </button>
        </div>
      </div>

      <div v-else class="error-container">
        <svg xmlns="http://www.w3.org/2000/svg" width="64" height="64" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1" stroke-linecap="round" stroke-linejoin="round">
          <circle cx="12" cy="12" r="10"></circle>
          <line x1="12" y1="8" x2="12" y2="12"></line>
          <line x1="12" y1="16" x2="12.01" y2="16"></line>
        </svg>
        <p>文章不存在或已被删除</p>
        <button @click="goBack" class="retry-button">返回</button>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent, ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import ArticleService from '../services/articleService'
import { ArticleWithCategory } from '../types/article'

export default defineComponent({
  name: 'ArticleDetail',
  setup() {
    const route = useRoute()
    const router = useRouter()
    const article = ref<ArticleWithCategory | null>(null)
    const loading = ref(true)

    const loadArticle = async () => {
      const articleId = route.params.id as string
      if (!articleId) {
        loading.value = false
        return
      }

      try {
        article.value = await ArticleService.getArticleById(Number(articleId))
      } catch (error) {
        console.error('Failed to load article:', error)
      } finally {
        loading.value = false
      }
    }

    const goBack = () => {
      router.back()
    }

    const formatDate = (date: string) => {
      const d = new Date(date)
      return d.toLocaleDateString('zh-CN', {
        year: 'numeric',
        month: 'long',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
      })
    }

    const formatContent = (content: string) => {
      return content
        .replace(/\n/g, '<br>')
        .replace(/\*\*(.*?)\*\*/g, '<strong>$1</strong>')
        .replace(/\*(.*?)\*/g, '<em>$1</em>')
        .replace(/`(.*?)`/g, '<code>$1</code>')
    }

    const editArticle = () => {
      router.push(`/articles/${article.value?.id}/edit`)
    }

    const deleteArticle = () => {
      if (confirm('确定要删除这篇文章吗？')) {
        router.push(`/articles`)
      }
    }

    onMounted(() => {
      loadArticle()
    })

    return {
      article,
      loading,
      goBack,
      formatDate,
      formatContent,
      editArticle,
      deleteArticle
    }
  }
})
</script>

<style scoped>
.article-detail-page {
  padding: 2rem 1.5rem;
  min-height: 100vh;
  background: linear-gradient(135deg, #F9FAFB 0%, #FFFFFF 100%);
}

.container {
  max-width: 800px;
  margin: 0 auto;
}

.back-button {
  display: inline-flex;
  align-items: center;
  gap: 0.5rem;
  padding: 0.75rem 1.5rem;
  background-color: white;
  border: 1px solid #E5E7EB;
  border-radius: 8px;
  color: #6B7280;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease-in-out;
  margin-bottom: 2rem;
}

.back-button:hover {
  background-color: #F3F4F6;
  color: #1F2937;
  border-color: #D1D5DB;
}

.loading-container,
.error-container {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 6rem 2rem;
  color: #6B7280;
  text-align: center;
}

.spinner {
  width: 40px;
  height: 40px;
  border: 3px solid #E5E7EB;
  border-top-color: #3B82F6;
  border-radius: 50%;
  animation: spin 0.8s linear infinite;
  margin-bottom: 1rem;
}

@keyframes spin {
  to {
    transform: rotate(360deg);
  }
}

.error-container svg {
  color: #D1D5DB;
  margin-bottom: 1.5rem;
}

.error-container p {
  font-size: 1.125rem;
  margin: 0 0 1.5rem 0;
}

.retry-button {
  padding: 0.75rem 1.5rem;
  background-color: #3B82F6;
  color: white;
  border: none;
  border-radius: 6px;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease-in-out;
}

.retry-button:hover {
  background-color: #1D4ED8;
}

.article-content {
  background: white;
  border-radius: 16px;
  padding: 3rem;
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.article-header {
  margin-bottom: 2.5rem;
}

.article-title {
  font-size: 2.5rem;
  font-weight: 700;
  color: #1F2937;
  line-height: 1.3;
  margin: 0 0 1.5rem 0;
}

.article-meta {
  display: flex;
  align-items: center;
  gap: 1rem;
  flex-wrap: wrap;
}

.category-tag {
  display: inline-block;
  background: linear-gradient(135deg, #3B82F6 0%, #1D4ED8 100%);
  color: white;
  padding: 0.5rem 1rem;
  border-radius: 9999px;
  font-size: 0.875rem;
  font-weight: 500;
}

.publish-time {
  font-size: 0.875rem;
  color: #6B7280;
}

.article-body {
  line-height: 1.8;
  color: #374151;
}

.content-text {
  font-size: 1.125rem;
  font-weight: 400;
}

.content-text p {
  margin-bottom: 1.5rem;
}

.content-text h2 {
  font-size: 1.75rem;
  font-weight: 600;
  color: #1F2937;
  margin: 2rem 0 1rem 0;
}

.content-text h3 {
  font-size: 1.5rem;
  font-weight: 600;
  color: #1F2937;
  margin: 1.5rem 0 0.75rem 0;
}

.content-text ul,
.content-text ol {
  margin: 1rem 0 1.5rem 0;
  padding-left: 2rem;
}

.content-text li {
  margin-bottom: 0.5rem;
}

.content-text code {
  background-color: #F3F4F6;
  color: #EF4444;
  padding: 0.25rem 0.5rem;
  border-radius: 4px;
  font-family: 'Courier New', monospace;
  font-size: 0.875rem;
}

.content-text pre {
  background-color: #1F2937;
  color: #F9FAFB;
  padding: 1.5rem;
  border-radius: 8px;
  overflow-x: auto;
  margin: 1.5rem 0;
}

.content-text pre code {
  background-color: transparent;
  color: inherit;
  padding: 0;
}

.article-footer {
  display: flex;
  gap: 1rem;
  margin-top: 3rem;
  padding-top: 2rem;
  border-top: 1px solid #E5E7EB;
}

.article-actions-bar {
  display: flex;
  gap: 1rem;
  margin-bottom: 2rem;
}

.edit-btn {
  background-color: #3B82F6;
  color: white;
}

.edit-btn:hover {
  background-color: #1D4ED8;
  transform: translateY(-2px);
  box-shadow: 0 4px 6px rgba(59, 130, 246, 0.3);
}

.delete-btn {
  background-color: #F3F4F6;
  color: #1F2937;
}

.delete-btn:hover {
  background-color: #E5E7EB;
  color: #EF4444;
  transform: translateY(-2px);
  box-shadow: 0 4px 6px rgba(239, 68, 68, 0.3);
}

.action-button {
  display: inline-flex;
  align-items: center;
  gap: 0.5rem;
  padding: 0.75rem 1.5rem;
  background-color: #3B82F6;
  color: white;
  border: none;
  border-radius: 6px;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease-in-out;
}

.action-button:hover {
  background-color: #1D4ED8;
  transform: translateY(-2px);
  box-shadow: 0 4px 6px rgba(59, 130, 246, 0.3);
}

.action-button:active {
  transform: translateY(0);
}

@media (max-width: 768px) {
  .article-content {
    padding: 1.5rem;
  }

  .article-title {
    font-size: 1.75rem;
  }

  .article-footer {
    flex-direction: column;
  }

  .action-button {
    width: 100%;
    justify-content: center;
  }
}
</style>
