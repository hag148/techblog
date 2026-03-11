<template>
  <div class="search-bar">
    <div class="search-container">
      <div class="search-icon">
        <svg xmlns="http://www.w3.org/2000/svg" width="20" height="20" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
          <circle cx="11" cy="11" r="8"></circle>
          <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
        </svg>
      </div>
      <input
        v-model="searchQuery"
        @input="handleSearch"
        @keyup.enter="handleSearch"
        placeholder="搜索文章标题或内容..."
        class="search-input"
      />
      <button @click="handleSearch" class="search-btn" :disabled="!searchQuery.trim()">
        <span v-if="loading" class="loading-spinner"></span>
        <span v-else>搜索</span>
      </button>
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'

export default defineComponent({
  name: 'SearchBar',
  data() {
    return {
      searchQuery: '',
      loading: false
    }
  },
  methods: {
    async handleSearch() {
      if (!this.searchQuery.trim()) return

      this.loading = true
      try {
        // 触发搜索事件
        this.$emit('search', this.searchQuery)
      } finally {
        this.loading = false
      }
    }
  }
})
</script>

<style scoped>
.search-bar {
  padding: 1.5rem 1.5rem 0 1.5rem;
}

.search-container {
  display: flex;
  align-items: center;
  gap: 0.75rem;
  max-width: 800px;
  margin: 0 auto;
  background: white;
  padding: 0.5rem;
  border-radius: 12px;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  transition: box-shadow 0.2s ease-in-out;
}

.search-container:focus-within {
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
}

.search-icon {
  display: flex;
  align-items: center;
  justify-content: center;
  color: #9CA3AF;
  margin-right: 0.5rem;
}

.search-icon svg {
  width: 20px;
  height: 20px;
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
</style>