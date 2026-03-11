<template>
  <div class="article-edit-page">
    <div class="page-header">
      <h1>{{ isEdit ? '编辑文章' : '创建新文章' }}</h1>
    </div>
    <div class="content-section">
      <ArticleForm :is-edit="isEdit" :article-data="article" :loading="loading" />
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent, ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import ArticleForm from '../components/ArticleForm.vue'
import ArticleService from '../services/articleService'
import { ArticleWithCategory } from '../types/article'

export default defineComponent({
  name: 'ArticleEdit',
  components: {
    ArticleForm
  },
  setup() {
    const route = useRoute()
    const isEdit = ref(false)
    const article = ref<ArticleWithCategory | null>(null)
    const loading = ref(true)

    onMounted(() => {
      // 判断是编辑还是创建
      isEdit.value = route.path.includes('/edit')

      if (isEdit.value) {
        // 从 localStorage 读取文章数据
        const articleData = localStorage.getItem('editingArticle')
        if (articleData) {
          try {
            article.value = JSON.parse(articleData)
          } catch (error) {
            console.error('Failed to parse article data:', error)
          }
        }
        // 清除 localStorage
        localStorage.removeItem('editingArticle')
      }
    })

    return {
      isEdit,
      article,
      loading
    }
  }
})
</script>

<style scoped>
.article-edit-page {
  padding: 2rem 1.5rem;
  max-width: 1200px;
  margin: 0 auto;
}

.page-header {
  margin-bottom: 2rem;
  padding-bottom: 1rem;
  border-bottom: 2px solid #E5E7EB;
}

.page-header h1 {
  font-size: 2rem;
  font-weight: 600;
  color: #1F2937;
  margin: 0;
}
</style>
