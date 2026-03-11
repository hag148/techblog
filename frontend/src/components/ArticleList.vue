<template>
  <div class="article-list">
    <h2 class="section-title">文章列表</h2>
    <div class="filter-section">
      <select v-model="selectedCategory" @change="loadArticles" class="category-filter">
        <option value="">所有分类</option>
        <option v-for="category in categories" :key="category.id" :value="category.id">
          {{ category.name }}
        </option>
      </select>
    </div>
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="articles.length === 0" class="empty">暂无文章</div>
    <div v-if="selectedArticleIds.length > 0" class="batch-actions">
      <span class="selected-count">已选择 {{ selectedArticleIds.length }} 篇文章</span>
      <button @click="batchDeleteArticles" class="batch-delete-btn" :disabled="loading">
        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
          <polyline points="3 6 5 6 21 6"></polyline>
          <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
        </svg>
        批量删除
      </button>
    </div>
    <div class="articles-grid">
      <div v-for="article in articles" :key="article.id" class="article-card">
        <h3 class="article-title">{{ article.title }}</h3>
        <p class="article-content">{{ article.content }}</p>
        <span v-if="article.categoryName" class="category-tag">{{ article.categoryName }}</span>
        <div class="article-meta">
          <span class="article-date">{{ formatDate(article.createdAt) }}</span>
        </div>
        <div class="article-actions">
          <button @click.stop="editArticle(article)" class="action-btn edit-btn">
            <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <path d="M11 4H4a2 2 0 0 0-2 2v14a2 2 0 0 0 2 2h14a2 2 0 0 0 2-2v-7"></path>
              <path d="M18.5 2.5a2.121 2.121 0 0 1 3 3L12 15l-4 1 1-4 9.5-9.5z"></path>
            </svg>
            编辑
          </button>
          <button @click.stop="toggleSelectArticle(article.id)" class="action-btn select-btn" :class="{ selected: selectedArticleIds.includes(article.id) }">
            <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <polyline points="20 6 9 17 4 12"></polyline>
            </svg>
            {{ selectedArticleIds.includes(article.id) ? '已选' : '选择' }}
          </button>
          <button @click.stop="deleteArticle(article.id)" class="action-btn delete-btn">
            <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
              <polyline points="3 6 5 6 21 6"></polyline>
              <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
            </svg>
            删除
          </button>
        </div>
      </div>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent, ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import ArticleService from '../services/articleService'
import CategoryService from '../services/categoryService'

export default defineComponent({
  name: 'ArticleList',
  setup() {
    const router = useRouter()
    const articles = ref<any[]>([])
    const categories = ref<any[]>([])
    const selectedCategory = ref('')
    const selectedArticleIds = ref<number[]>([])
    const loading = ref(false)
    const message = ref('')
    const messageType = ref<'success' | 'error'>('success')

    const showMessage = (msg: string, type: 'success' | 'error') => {
      message.value = msg
      messageType.value = type
      setTimeout(() => {
        message.value = ''
      }, 3000)
    }

    const editArticle = (article: any) => {
      // 将文章数据存储到 localStorage，供编辑页面使用
      localStorage.setItem('editingArticle', JSON.stringify(article))
      router.push(`/articles/${article.id}/edit`)
    }

    const toggleSelectArticle = (id: number) => {
      const index = selectedArticleIds.value.indexOf(id)
      if (index > -1) {
        selectedArticleIds.value.splice(index, 1)
      } else {
        selectedArticleIds.value.push(id)
      }
    }

    const deleteArticle = async (id: number) => {
      if (confirm('确定要删除这篇文章吗？')) {
        try {
          const success = await ArticleService.deleteArticle(id)
          if (success) {
            showMessage('文章删除成功！', 'success')
            loadArticles()
          } else {
            showMessage('文章删除失败！', 'error')
          }
        } catch (error) {
          console.error('Failed to delete article:', error)
          showMessage('删除失败，请稍后重试！', 'error')
        }
      }
    }

    const batchDeleteArticles = async () => {
      if (selectedArticleIds.value.length === 0) {
        showMessage('请先选择要删除的文章', 'error')
        return
      }

      if (confirm(`确定要删除选中的 ${selectedArticleIds.value.length} 篇文章吗？`)) {
        try {
          const success = await ArticleService.batchDeleteArticles(selectedArticleIds.value)
          if (success) {
            showMessage(`成功删除 ${selectedArticleIds.value.length} 篇文章！`, 'success')
            selectedArticleIds.value = []
            loadArticles()
          } else {
            showMessage('批量删除失败！', 'error')
          }
        } catch (error) {
          console.error('Failed to batch delete articles:', error)
          showMessage('批量删除失败，请稍后重试！', 'error')
        }
      }
    }

    const loadArticles = async () => {
      loading.value = true
      try {
        if (selectedCategory.value) {
          articles.value = await ArticleService.getArticlesByCategory(Number(selectedCategory.value))
        } else {
          articles.value = await ArticleService.getAllArticles()
        }
      } catch (error) {
        console.error('Failed to load articles:', error)
      } finally {
        loading.value = false
      }
    }

    const loadCategories = async () => {
      try {
        categories.value = await CategoryService.getAllCategories()
      } catch (error) {
        console.error('Failed to load categories:', error)
      }
    }

    const formatDate = (date: string) => {
      const d = new Date(date)
      return d.toLocaleDateString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit'
      })
    }

    onMounted(() => {
      loadCategories()
      loadArticles()
    })

    return {
      articles,
      loading,
      editArticle,
      deleteArticle,
      formatDate,
      message,
      messageType,
      categories,
      selectedCategory,
      selectedArticleIds
    }
  }
})
</script>

<style scoped>
.article-list {
  padding: 2rem 1.5rem;
  max-width: 1200px;
  margin: 0 auto;
}

.section-title {
  font-size: 2rem;
  font-weight: 600;
  margin-bottom: 1.5rem;
  color: #1F2937;
}

.filter-section {
  margin-bottom: 2rem;
}

.category-filter {
  width: 100%;
  max-width: 300px;
  padding: 0.75rem 1rem;
  border: 1px solid #D1D5DB;
  border-radius: 6px;
  font-size: 1rem;
  background-color: white;
  cursor: pointer;
  transition: all 0.2s ease-in-out;
}

.category-filter:focus {
  outline: none;
  border-color: #3B82F6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.category-filter:hover {
  border-color: #9CA3AF;
}

.loading {
  text-align: center;
  padding: 2rem;
  color: #6B7280;
  font-size: 1rem;
}

.empty {
  text-align: center;
  padding: 2rem;
  color: #6B7280;
  font-size: 1rem;
}

.articles-grid {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(300px, 1fr));
  gap: 1.5rem;
}

.article-card {
  background: white;
  border-radius: 8px;
  padding: 1.5rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  transition: box-shadow 0.2s ease-in-out, transform 0.2s ease-in-out;
  cursor: pointer;
}

.article-card:hover {
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  transform: translateY(-2px);
}

.article-title {
  font-size: 1.25rem;
  font-weight: 600;
  margin: 0 0 0.75rem 0;
  color: #1F2937;
}

.article-content {
  font-size: 1rem;
  color: #6B7280;
  line-height: 1.6;
  margin: 0 0 1rem 0;
  display: -webkit-box;
  -webkit-line-clamp: 3;
  -webkit-box-orient: vertical;
  overflow: hidden;
}

.category-tag {
  display: inline-block;
  background-color: #3B82F6;
  color: white;
  padding: 0.25rem 0.75rem;
  border-radius: 9999px;
  font-size: 0.875rem;
  font-weight: 500;
  margin-right: 0.5rem;
}

.article-meta {
  margin-top: 1rem;
  padding-top: 1rem;
  border-top: 1px solid #E5E7EB;
}

.article-date {
  font-size: 0.875rem;
  color: #6B7280;
}

.article-actions {
  display: flex;
  gap: 0.5rem;
  margin-top: 1rem;
  padding-top: 1rem;
  border-top: 1px solid #E5E7EB;
}

.action-btn {
  display: inline-flex;
  align-items: center;
  gap: 0.375rem;
  padding: 0.375rem 0.75rem;
  border-radius: 6px;
  font-size: 0.875rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease-in-out;
  border: none;
}

.edit-btn {
  background-color: #3B82F6;
  color: white;
}

.edit-btn:hover {
  background-color: #1D4ED8;
  transform: translateY(-1px);
}

.select-btn {
  background-color: #F3F4F6;
  color: #1F2937;
}

.select-btn:hover {
  background-color: #E5E7EB;
  transform: translateY(-1px);
}

.select-btn.selected {
  background-color: #3B82F6;
  color: white;
}

.delete-btn {
  background-color: #F3F4F6;
  color: #1F2937;
}

.delete-btn:hover {
  background-color: #E5E7EB;
  color: #EF4444;
  transform: translateY(-1px);
}

.message {
  margin-top: 1rem;
  padding: 1rem;
  border-radius: 6px;
  text-align: center;
  font-weight: 500;
}

.message.success {
  background-color: #D1FAE5;
  color: #065F46;
}

.message.error {
  background-color: #FEE2E2;
  color: #991B1B;
}

.batch-actions {
  display: flex;
  align-items: center;
  gap: 1rem;
  padding: 1rem;
  background-color: #F3F4F6;
  border-radius: 8px;
  margin-bottom: 1rem;
}

.selected-count {
  font-size: 0.875rem;
  color: #1F2937;
  font-weight: 500;
}

.batch-delete-btn {
  background-color: #EF4444;
  color: white;
  padding: 0.5rem 1rem;
  border: none;
  border-radius: 6px;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 0.5rem;
  font-size: 0.875rem;
  font-weight: 500;
  transition: all 0.2s ease-in-out;
}

.batch-delete-btn:hover:not(:disabled) {
  background-color: #DC2626;
  transform: translateY(-2px);
}

.batch-delete-btn:active:not(:disabled) {
  transform: translateY(0);
}

.batch-delete-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}
</style>