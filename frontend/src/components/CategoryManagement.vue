<template>
  <div class="category-management">
    <h2 class="section-title">分类管理</h2>
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="categories.length === 0" class="empty">暂无分类</div>
    <div v-else class="category-list">
      <div v-for="category in categories" :key="category.id" class="category-card">
        <div class="category-info">
          <input type="checkbox" v-model="selectedCategories" :value="category.id" class="category-checkbox" />
          <span class="category-name">{{ category.name }}</span>
        </div>
        <button @click="deleteCategory(category.id)" class="delete-btn" :disabled="loading">
          <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <polyline points="3 6 5 6 21 6"></polyline>
            <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
          </svg>
          删除
        </button>
      </div>
    </div>
    <div class="batch-actions" v-if="selectedCategories.length > 0">
      <span class="selected-count">已选择 {{ selectedCategories.length }} 个分类</span>
      <button @click="batchDeleteCategories" class="batch-delete-btn" :disabled="loading">
        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
          <polyline points="3 6 5 6 21 6"></polyline>
          <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
        </svg>
        批量删除
      </button>
    </div>
    <div class="add-category">
      <input
        v-model="newCategory"
        placeholder="输入新分类名称"
        @keyup.enter="addCategory"
      />
      <button @click="addCategory" class="add-btn" :disabled="!newCategory.trim() || loading">
        <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
          <line x1="12" y1="5" x2="12" y2="19"></line>
          <line x1="5" y1="12" x2="19" y2="12"></line>
        </svg>
        添加
      </button>
    </div>
    <div v-if="message" :class="['message', messageType]">
      {{ message }}
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import CategoryService from '../services/categoryService'

export default defineComponent({
  name: 'CategoryManagement',
  data() {
    return {
      categories: [] as any[],
      newCategory: '',
      loading: false,
      message: '',
      messageType: 'success' as 'success' | 'error',
      selectedCategories: [] as number[]
    }
  },
  async mounted() {
    await this.loadCategories()
  },
  methods: {
    async loadCategories() {
      this.loading = true
      try {
        this.categories = await CategoryService.getAllCategories()
      } catch (error) {
        console.error('Failed to load categories:', error)
        this.showMessage('加载分类失败', 'error')
      } finally {
        this.loading = false
      }
    },
    async addCategory() {
      if (!this.newCategory.trim()) return

      this.loading = true
      try {
        const success = await CategoryService.createCategory({ name: this.newCategory.trim() })
        if (success) {
          this.showMessage('分类添加成功', 'success')
          this.newCategory = ''
          await this.loadCategories()
        } else {
          this.showMessage('分类添加失败', 'error')
        }
      } catch (error) {
        console.error('Failed to add category:', error)
        this.showMessage('添加分类失败，请稍后重试', 'error')
      } finally {
        this.loading = false
      }
    },
    async deleteCategory(id: number) {
      if (confirm('确定要删除这个分类吗？此操作不可恢复。')) {
        this.loading = true
        try {
          const success = await CategoryService.deleteCategory(id)
          if (success) {
            this.showMessage('分类删除成功', 'success')
            await this.loadCategories()
          } else {
            this.showMessage('分类删除失败', 'error')
          }
        } catch (error) {
          console.error('Failed to delete category:', error)
          this.showMessage('删除分类失败，请稍后重试', 'error')
        } finally {
          this.loading = false
        }
      }
    },
    async batchDeleteCategories() {
      if (confirm(`确定要删除选中的 ${this.selectedCategories.length} 个分类吗？此操作不可恢复。`)) {
        this.loading = true
        try {
          let successCount = 0
          for (const id of this.selectedCategories) {
            const success = await CategoryService.deleteCategory(id)
            if (success) successCount++
          }
          this.showMessage(`成功删除 ${successCount} 个分类`, 'success')
          this.selectedCategories = []
          await this.loadCategories()
        } catch (error) {
          console.error('Failed to batch delete categories:', error)
          this.showMessage('批量删除失败，请稍后重试', 'error')
        } finally {
          this.loading = false
        }
      }
    },
    showMessage(msg: string, type: 'success' | 'error') {
      this.message = msg
      this.messageType = type
      setTimeout(() => {
        this.message = ''
      }, 3000)
    }
  }
})
</script>

<style scoped>
.category-management {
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

.category-list {
  display: grid;
  grid-template-columns: repeat(auto-fill, minmax(250px, 1fr));
  gap: 1rem;
  margin-bottom: 2rem;
}

.category-card {
  background: white;
  border-radius: 8px;
  padding: 1.5rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  display: flex;
  justify-content: space-between;
  align-items: center;
  transition: box-shadow 0.2s ease-in-out, transform 0.2s ease-in-out;
}

.category-card:hover {
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  transform: translateY(-2px);
}

.category-info {
  flex: 1;
  display: flex;
  align-items: center;
  gap: 0.75rem;
}

.category-checkbox {
  width: 18px;
  height: 18px;
  cursor: pointer;
  accent-color: #3B82F6;
}

.category-name {
  font-size: 1.125rem;
  font-weight: 500;
  color: #1F2937;
}

.delete-btn {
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
  margin-left: 1rem;
}

.delete-btn:hover:not(:disabled) {
  background-color: #DC2626;
  transform: translateY(-2px);
}

.delete-btn:active:not(:disabled) {
  transform: translateY(0);
}

.delete-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.add-category {
  display: flex;
  gap: 1rem;
  max-width: 600px;
}

input {
  flex: 1;
  padding: 0.75rem;
  border: 1px solid #D1D5DB;
  border-radius: 6px;
  font-size: 1rem;
  transition: all 0.2s ease-in-out;
  font-family: inherit;
}

input:focus {
  outline: none;
  border-color: #3B82F6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

input::placeholder {
  color: #9CA3AF;
}

.add-btn {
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

.add-btn:hover:not(:disabled) {
  background-color: #1D4ED8;
  transform: translateY(-2px);
}

.add-btn:active:not(:disabled) {
  transform: translateY(0);
}

.add-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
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