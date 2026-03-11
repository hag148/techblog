<template>
  <div class="search-page">
    <div class="search-header">
      <h1>搜索文章</h1>
      <p class="search-subtitle">搜索关键词查看相关文章</p>
    </div>

    <div v-if="searchQuery" class="search-container">
      <div class="search-input-wrapper">
        <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round" class="search-icon">
          <circle cx="11" cy="11" r="8"></circle>
          <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
        </svg>
        <input
          v-model="searchQuery"
          @input="handleSearch"
          @keyup.enter="handleSearch"
          placeholder="输入关键词搜索..."
          class="search-input"
        />
        <button @click="handleSearch" class="search-btn" :disabled="!searchQuery.trim() || loading">
          <span v-if="loading" class="loading-spinner"></span>
          <span v-else>搜索</span>
        </button>
      </div>
    </div>

    <div v-if="searchResults.length === 0 && searchQuery && !loading" class="no-results">
      <svg xmlns="http://www.w3.org/2000/svg" width="64" height="64" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1" stroke-linecap="round" stroke-linejoin="round" class="no-results-icon">
        <circle cx="11" cy="11" r="8"></circle>
        <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
      </svg>
      <p>没有找到与 "{{ searchQuery }}" 相关的文章</p>
      <p class="suggestion">尝试使用其他关键词或清除搜索条件</p>
    </div>

    <div v-else-if="searchResults.length > 0" class="results">
      <h2 class="results-title">找到 {{ searchResults.length }} 篇相关文章</h2>
      <ArticleList :articles="searchResults" />
    </div>

    <div v-else class="welcome">
      <svg xmlns="http://www.w3.org/2000/svg" width="64" height="64" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="1" stroke-linecap="round" stroke-linejoin="round" class="welcome-icon">
        <circle cx="11" cy="11" r="8"></circle>
        <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
      </svg>
      <h2>开始搜索</h2>
      <p>输入关键词查找您感兴趣的文章</p>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import ArticleList from '../components/ArticleList.vue'
import ArticleService from '../services/articleService'

export default defineComponent({
  name: 'Search',
  components: {
    ArticleList
  },
  data() {
    return {
      searchQuery: '',
      searchResults: [] as any[],
      loading: false
    }
  },
  mounted() {
    this.searchQuery = this.$route.query.q as string || ''
    if (this.searchQuery) {
      this.performSearch(this.searchQuery)
    }
  },
  watch: {
    '$route.query.q'(newQuery) {
      this.searchQuery = newQuery || ''
      if (this.searchQuery) {
        this.performSearch(this.searchQuery)
      } else {
        this.searchResults = []
      }
    }
  },
  methods: {
    async performSearch(query: string) {
      if (!query.trim()) return

      this.loading = true
      try {
        this.searchResults = await ArticleService.searchArticles(query)
      } catch (error) {
        console.error('Failed to search articles:', error)
        this.searchResults = []
      } finally {
        this.loading = false
      }
    },
    handleSearch() {
      this.performSearch(this.searchQuery)
    }
  }
})
</script>

<style scoped>
.search-page {
  padding: 2rem 1.5rem;
  max-width: 1200px;
  margin: 0 auto;
}

.search-header {
  text-align: center;
  margin-bottom: 3rem;
}

.search-header h1 {
  font-size: 2.5rem;
  font-weight: 700;
  color: #1F2937;
  margin: 0 0 0.5rem 0;
}

.search-subtitle {
  font-size: 1.125rem;
  color: #6B7280;
  margin: 0;
}

.search-container {
  max-width: 600px;
  margin: 0 auto 3rem auto;
}

.search-input-wrapper {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  background: white;
  padding: 0.5rem;
  border-radius: 12px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  transition: box-shadow 0.2s ease-in-out;
}

.search-input-wrapper:focus-within {
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.search-icon {
  color: #9CA3AF;
  margin-left: 0.5rem;
}

.search-input {
  flex: 1;
  padding: 0.75rem 1rem;
  border: none;
  font-size: 1rem;
  outline: none;
  font-family: inherit;
}

.search-input::placeholder {
  color: #9CA3AF;
}

.search-btn {
  background-color: #3B82F6;
  color: white;
  padding: 0.75rem 1.5rem;
  border: none;
  border-radius: 8px;
  font-size: 1rem;
  font-weight: 500;
  cursor: pointer;
  display: flex;
  align-items: center;
  gap: 0.5rem;
  transition: all 0.2s ease-in-out;
}

.search-btn:hover:not(:disabled) {
  background-color: #1D4ED8;
  transform: translateY(-2px);
}

.search-btn:active:not(:disabled) {
  transform: translateY(0);
}

.search-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.loading-spinner {
  display: inline-block;
  width: 1rem;
  height: 1rem;
  border: 2px solid rgba(255, 255, 255, 0.3);
  border-radius: 50%;
  border-top-color: white;
  animation: spin 0.8s linear infinite;
}

@keyframes spin {
  to {
    transform: rotate(360deg);
  }
}

.no-results {
  text-align: center;
  padding: 4rem 2rem;
  color: #6B7280;
}

.no-results-icon {
  color: #D1D5DB;
  margin-bottom: 1.5rem;
}

.no-results p {
  font-size: 1.125rem;
  margin: 0 0 0.5rem 0;
}

.suggestion {
  font-size: 0.875rem;
  color: #9CA3AF;
}

.results {
  margin-top: 2rem;
}

.results-title {
  font-size: 1.5rem;
  font-weight: 600;
  color: #1F2937;
  margin-bottom: 2rem;
}

.welcome {
  text-align: center;
  padding: 6rem 2rem;
  color: #6B7280;
}

.welcome-icon {
  color: #D1D5DB;
  margin-bottom: 1.5rem;
}

.welcome h2 {
  font-size: 1.5rem;
  font-weight: 600;
  color: #1F2937;
  margin: 0 0 0.5rem 0;
}

.welcome p {
  font-size: 1rem;
  margin: 0;
}
</style>