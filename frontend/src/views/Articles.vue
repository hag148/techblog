<template>
  <div class="articles-page">
    <div class="page-header">
      <h1>文章列表</h1>
      <button @click="createNewArticle" class="create-btn">
        <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
          <line x1="12" y1="5" x2="12" y2="19"></line>
          <line x1="5" y1="12" x2="19" y2="12"></line>
        </svg>
        创建新文章
      </button>
    </div>
    <div class="content-section">
      <ArticleList />
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import { useRouter } from 'vue-router'
import ArticleList from '../components/ArticleList.vue'

export default defineComponent({
  name: 'Articles',
  components: {
    ArticleList
  },
  setup() {
    const router = useRouter()

    const createNewArticle = () => {
      router.push('/articles/new')
    }

    return {
      createNewArticle
    }
  }
})
</script>

<style scoped>
.articles-page {
  padding: 2rem 1.5rem;
  max-width: 1200px;
  margin: 0 auto;
}

.page-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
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

.create-btn {
  background-color: #3B82F6;
  color: white;
  padding: 0.75rem 1.5rem;
  border: none;
  border-radius: 6px;
  font-size: 1rem;
  font-weight: 500;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 0.5rem;
  transition: all 0.2s ease-in-out;
}

.create-btn:hover {
  background-color: #1D4ED8;
  transform: translateY(-2px);
}

.create-btn:active {
  transform: translateY(0);
}

.content-section {
  background: white;
  border-radius: 12px;
  padding: 2rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}
</style>