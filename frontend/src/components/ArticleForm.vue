<template>
  <div class="article-form">
    <h2 class="form-title">{{ isEdit ? '编辑文章' : '创建新文章' }}</h2>
    <form @submit.prevent="handleSubmit" class="form-container">
      <div class="form-group">
        <label for="title">标题 <span class="required">*</span></label>
        <input
          type="text"
          id="title"
          v-model="form.title"
          required
          placeholder="请输入文章标题"
          class="title-input"
        />
      </div>

      <div class="form-row">
        <div class="form-group form-group-main">
          <label for="content">内容 <span class="required">*</span></label>
          <div class="editor-container">
            <div class="editor-toolbar">
              <span class="toolbar-title">Markdown 编辑器</span>
              <button type="button" class="toolbar-btn" @click="togglePreview" :class="{ active: showPreview }">
                <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                  <path d="M1 12s4-8 11-8 11 8 11 8-4 8-11 8-11-8-11-8z"></path>
                  <circle cx="12" cy="12" r="3"></circle>
                </svg>
                {{ showPreview ? '编辑' : '预览' }}
              </button>
            </div>
            <div v-if="!showPreview" class="editor-wrapper">
              <MdEditor
                v-model="form.content"
                height="600px"
                :toolbar="['bold', 'italic', 'strikeThrough', '-', 'title', 'quote', 'unorderedList', 'orderedList', 'codeRow', 'code', 'link', 'table', '-', 'revoke', 'next', 'pageFullscreen', 'fullscreen', 'preview', 'htmlPreview', 'catalog']"
                placeholder="请输入 Markdown 格式的文章内容..."
              ></MdEditor>
            </div>
            <div v-else class="preview-wrapper">
              <MdPreview :modelValue="form.content" class="markdown-preview"></MdPreview>
            </div>
          </div>
        </div>

        <div class="form-group form-group-sidebar">
          <div class="sidebar-section">
            <h3 class="sidebar-title">文章信息</h3>

            <div class="sidebar-item">
              <label for="category">分类 <span class="required">*</span></label>
              <div class="category-search-wrapper">
                <div class="search-input-container">
                  <svg class="search-icon" xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <circle cx="11" cy="11" r="8"></circle>
                    <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
                  </svg>
                  <input
                    type="text"
                    id="category-search"
                    v-model="categorySearch"
                    placeholder="搜索分类..."
                    class="category-search-input"
                    @input="filterCategories"
                  />
                  <button
                    v-if="categorySearch"
                    type="button"
                    class="clear-btn"
                    @click="clearSearch"
                    aria-label="清除搜索"
                  >
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                      <line x1="18" y1="6" x2="6" y2="18"></line>
                      <line x1="6" y1="6" x2="18" y2="18"></line>
                    </svg>
                  </button>
                </div>
                <div class="category-dropdown" v-if="filteredCategories.length > 0" ref="dropdownRef">
                  <div v-if="filteredCategories.length === 0" class="dropdown-empty">
                    <svg xmlns="http://www.w3.org/2000/svg" width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="#D1D5DB" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
                      <circle cx="11" cy="11" r="8"></circle>
                      <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
                    </svg>
                    <p>未找到匹配的分类</p>
                    <p class="empty-hint">尝试使用其他关键词或清除搜索条件</p>
                  </div>
                  <div
                    v-else
                    v-for="category in filteredCategories"
                    :key="category.id"
                    class="category-option"
                    :class="{ selected: form.category && form.category.id === category.id }"
                    @click="selectCategory(category)"
                  >
                    <span>{{ category.name }}</span>
                    <span v-if="form.category && form.category.id === category.id" class="check-icon">
                      <svg xmlns="http://www.w3.org/2000/svg" width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="3" stroke-linecap="round" stroke-linejoin="round">
                        <polyline points="20 6 9 17 4 12"></polyline>
                      </svg>
                    </span>
                  </div>
                </div>
              </div>
              <div v-if="form.category" class="selected-category">
                <span class="category-tag">{{ form.category.name }}</span>
                <button type="button" class="remove-category" @click="removeCategory">
                  <svg xmlns="http://www.w3.org/2000/svg" width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <line x1="18" y1="6" x2="6" y2="18"></line>
                    <line x1="6" y1="6" x2="18" y2="18"></line>
                  </svg>
                </button>
              </div>
            </div>

            <div class="sidebar-item">
              <label for="tags">标签 <span class="optional">（可选）</span></label>
              <div class="tags-search-wrapper">
                <div class="search-input-container">
                  <svg class="search-icon" xmlns="http://www.w3.org/2000/svg" width="18" height="18" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                    <circle cx="11" cy="11" r="8"></circle>
                    <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
                  </svg>
                  <input
                    type="text"
                    id="tags-search"
                    v-model="tagSearch"
                    placeholder="搜索标签..."
                    class="tags-search-input"
                    @input="filterTags"
                  />
                  <button
                    v-if="tagSearch"
                    type="button"
                    class="clear-btn"
                    @click="clearTagSearch"
                    aria-label="清除搜索"
                  >
                    <svg xmlns="http://www.w3.org/2000/svg" width="16" height="16" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                      <line x1="18" y1="6" x2="6" y2="18"></line>
                      <line x1="6" y1="6" x2="18" y2="18"></line>
                    </svg>
                  </button>
                </div>
                <div class="tags-dropdown" v-if="filteredTags.length > 0" ref="tagsDropdownRef">
                  <div v-if="filteredTags.length === 0" class="dropdown-empty">
                    <svg xmlns="http://www.w3.org/2000/svg" width="40" height="40" viewBox="0 0 24 24" fill="none" stroke="#D1D5DB" stroke-width="1.5" stroke-linecap="round" stroke-linejoin="round">
                      <circle cx="11" cy="11" r="8"></circle>
                      <line x1="21" y1="21" x2="16.65" y2="16.65"></line>
                    </svg>
                    <p>未找到匹配的标签</p>
                    <p class="empty-hint">尝试使用其他关键词或清除搜索条件</p>
                  </div>
                  <div
                    v-else
                    v-for="tag in filteredTags"
                    :key="tag.id"
                    class="tag-option"
                    :class="{ selected: isTagSelected(tag.id) }"
                    @click="toggleTag(tag)"
                  >
                    <span>{{ tag.name }}</span>
                    <span v-if="isTagSelected(tag.id)" class="check-icon">
                      <svg xmlns="http://www.w3.org/2000/svg" width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="3" stroke-linecap="round" stroke-linejoin="round">
                        <polyline points="20 6 9 17 4 12"></polyline>
                      </svg>
                    </span>
                  </div>
                </div>
              </div>
              <div v-if="form.tags && form.tags.length > 0" class="selected-tags">
                <span
                  v-for="tag in form.tags"
                  :key="tag.id"
                  class="selected-tag"
                >
                  {{ tag.name }}
                  <button type="button" class="remove-tag" @click="removeTag(tag)">
                    <svg xmlns="http://www.w3.org/2000/svg" width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                      <line x1="18" y1="6" x2="6" y2="18"></line>
                      <line x1="6" y1="6" x2="18" y2="18"></line>
                    </svg>
                  </button>
                </span>
              </div>
            </div>
          </div>
        </div>
      </div>

      <div class="form-actions">
        <button type="submit" class="submit-btn" :disabled="loading">
          <span v-if="loading" class="loading-spinner"></span>
          {{ loading ? '提交中...' : (isEdit ? '保存' : '创建') }}
        </button>
        <button type="button" class="cancel-btn" @click="handleCancel" :disabled="loading">
          取消
        </button>
      </div>
    </form>
    <div v-if="message" :class="['message', messageType]">
      {{ message }}
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent, ref, onMounted, onUnmounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import ArticleService from '../services/articleService'
import CategoryService from '../services/categoryService'
import TagService from '../services/tagService'
import { ArticleWithCategory } from '../types/article'
import { MdEditor, MdPreview } from 'md-editor-v3'
import 'md-editor-v3/lib/style.css'

export default defineComponent({
  name: 'ArticleForm',
  props: {
    isEdit: {
      type: Boolean,
      default: false
    },
    articleData: {
      type: Object as () => ArticleWithCategory | null,
      default: null
    },
    loading: {
      type: Boolean,
      default: false
    }
  },
  setup(props) {
    const form = ref({ title: '', content: '', category: null as { id: number, name: string } | null, tags: [] as { id: number, name: string }[] })
    const categories = ref<any[]>([])
    const filteredCategories = ref<any[]>([])
    const categorySearch = ref('')
    const tags = ref<any[]>([])
    const filteredTags = ref<any[]>([])
    const tagSearch = ref('')
    const showPreview = ref(false)
    const dropdownRef = ref<HTMLElement | null>(null)
    const tagsDropdownRef = ref<HTMLElement | null>(null)
    const router = useRouter()
    const route = useRoute()
    const message = ref('')
    const messageType = ref<'success' | 'error'>('success')

    const showMessage = (msg: string, type: 'success' | 'error') => {
      message.value = msg
      messageType.value = type
      setTimeout(() => {
        message.value = ''
      }, 3000)
    }

    const filterCategories = () => {
      if (!categorySearch.value) {
        filteredCategories.value = categories.value
      } else {
        const search = categorySearch.value.toLowerCase()
        filteredCategories.value = categories.value.filter(cat =>
          cat.name.toLowerCase().includes(search)
        )
      }
    }

    const selectCategory = (category: any) => {
      form.value.category = category
      categorySearch.value = ''
      filteredCategories.value = []
    }

    const clearSearch = () => {
      categorySearch.value = ''
      filteredCategories.value = []
    }

    const removeCategory = () => {
      form.value.category = null
    }

    const filterTags = () => {
      if (!tagSearch.value) {
        filteredTags.value = tags.value
      } else {
        const search = tagSearch.value.toLowerCase()
        filteredTags.value = tags.value.filter(tag =>
          tag.name.toLowerCase().includes(search)
        )
      }
    }

    const clearTagSearch = () => {
      tagSearch.value = ''
      filteredTags.value = []
    }

    const isTagSelected = (tagId: number) => {
      return form.value.tags.some(tag => tag.id === tagId)
    }

    const toggleTag = (tag: any) => {
      if (isTagSelected(tag.id)) {
        removeTag(tag)
      } else {
        form.value.tags.push(tag)
        tagSearch.value = ''
        filteredTags.value = []
      }
    }

    const removeTag = (tag: any) => {
      const index = form.value.tags.findIndex(t => t.id === tag.id)
      if (index > -1) {
        form.value.tags.splice(index, 1)
      }
    }

    const togglePreview = () => {
      showPreview.value = !showPreview.value
    }

    const handleClickOutside = (event: MouseEvent) => {
      if (dropdownRef.value && !dropdownRef.value.contains(event.target as Node)) {
        filteredCategories.value = []
      }
    }

    const handleTagsClickOutside = (event: MouseEvent) => {
      if (tagsDropdownRef.value && !tagsDropdownRef.value.contains(event.target as Node)) {
        filteredTags.value = []
      }
    }

    const handleKeydown = (event: KeyboardEvent) => {
      if (event.key === 'Escape') {
        filteredCategories.value = []
      }
    }

    const handleSubmit = async () => {
      try {
        loading.value = true

        const articleData = {
          title: form.value.title,
          content: form.value.content,
          category: form.value.category,
          tags: form.value.tags
        }

        if (props.isEdit) {
          const articleId = parseInt(route.params.id as string)
          const success = await ArticleService.updateArticle(articleId, articleData)
          if (success) {
            showMessage('文章更新成功！', 'success')
            router.push('/articles')
          } else {
            showMessage('文章更新失败！', 'error')
          }
        } else {
          const success = await ArticleService.createArticle(articleData)
          if (success) {
            showMessage('文章创建成功！', 'success')
            router.push('/articles')
          } else {
            showMessage('文章创建失败！', 'error')
          }
        }
      } catch (error) {
        console.error('Failed to submit form:', error)
        showMessage('提交失败，请稍后重试！', 'error')
      } finally {
        loading.value = false
      }
    }

    const handleCancel = () => {
      router.push('/articles')
    }

    onMounted(async () => {
      try {
        categories.value = await CategoryService.getAllCategories()
        filteredCategories.value = categories.value

        // 加载所有标签
        tags.value = await TagService.getAllTags()
        filteredTags.value = tags.value

        // 如果是编辑模式且有传入的文章数据，填充表单
        if (props.isEdit && props.articleData) {
          form.value = {
            title: props.articleData.title,
            content: props.articleData.content,
            category: props.articleData.category || null,
            tags: props.articleData.tags || []
          }
        }
      } catch (error) {
        console.error('Failed to load data:', error)
      }

      // 添加全局事件监听
      document.addEventListener('click', handleClickOutside)
      document.addEventListener('click', handleTagsClickOutside)
      document.addEventListener('keydown', handleKeydown)
    })

    onUnmounted(() => {
      // 移除全局事件监听
      document.removeEventListener('click', handleClickOutside)
      document.removeEventListener('click', handleTagsClickOutside)
      document.removeEventListener('keydown', handleKeydown)
    })

    return {
      form,
      categories,
      filteredCategories,
      categorySearch,
      tags,
      filteredTags,
      tagSearch,
      showPreview,
      dropdownRef,
      tagsDropdownRef,
      selectCategory,
      removeCategory,
      filterCategories,
      clearSearch,
      toggleTag,
      removeTag,
      isTagSelected,
      filterTags,
      clearTagSearch,
      togglePreview,
      handleSubmit,
      message,
      messageType,
      handleCancel
    }
  }
})
</script>

<style scoped>
.article-form {
  padding: 2rem 1.5rem;
  max-width: 1400px;
  margin: 0 auto;
}

.form-title {
  font-size: 2rem;
  font-weight: 600;
  margin-bottom: 2rem;
  color: #1F2937;
  text-align: center;
}

.form-container {
  background: white;
  border-radius: 12px;
  padding: 2rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
}

.sidebar-section {
  background: #F9FAFB;
  border-radius: 8px;
  padding: 1.5rem;
  height: fit-content;
}

.sidebar-title {
  font-size: 1.125rem;
  font-weight: 600;
  color: #1F2937;
  margin-bottom: 1.5rem;
  padding-bottom: 1rem;
  border-bottom: 2px solid #E5E7EB;
}

.sidebar-item {
  margin-bottom: 2rem;
}

.sidebar-item:last-child {
  margin-bottom: 0;
}

.form-group {
  margin-bottom: 1.5rem;
}

.form-row {
  display: grid;
  grid-template-columns: 1fr 320px;
  gap: 2rem;
}

.form-group-main {
  grid-column: 1;
}

.form-group-sidebar {
  grid-column: 2;
}

label {
  display: block;
  margin-bottom: 0.5rem;
  font-weight: 500;
  color: #1F2937;
}

.required {
  color: #EF4444;
}

.optional {
  color: #9CA3AF;
  font-weight: 400;
  font-size: 0.875rem;
}

.title-input {
  width: 100%;
  padding: 1rem;
  border: 1px solid #D1D5DB;
  border-radius: 8px;
  font-size: 1.125rem;
  font-weight: 600;
  transition: all 0.2s ease-in-out;
  font-family: inherit;
}

.title-input:focus {
  outline: none;
  border-color: #3B82F6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.title-input::placeholder {
  color: #9CA3AF;
}

.editor-container {
  display: flex;
  flex-direction: column;
  border: 1px solid #D1D5DB;
  border-radius: 8px;
  overflow: hidden;
}

.editor-toolbar {
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0.75rem 1rem;
  background: #F9FAFB;
  border-bottom: 1px solid #E5E7EB;
}

.toolbar-title {
  font-size: 0.875rem;
  font-weight: 500;
  color: #6B7280;
}

.toolbar-btn {
  display: inline-flex;
  align-items: center;
  gap: 0.5rem;
  padding: 0.5rem 1rem;
  background: white;
  border: 1px solid #D1D5DB;
  border-radius: 6px;
  font-size: 0.875rem;
  font-weight: 500;
  color: #1F2937;
  cursor: pointer;
  transition: all 0.2s ease-in-out;
}

.toolbar-btn:hover {
  background: #F3F4F6;
  border-color: #9CA3AF;
}

.toolbar-btn.active {
  background: #3B82F6;
  color: white;
  border-color: #3B82F6;
}

.editor-wrapper {
  min-height: 600px;
}

.preview-wrapper {
  min-height: 600px;
  padding: 2rem;
  background: white;
  overflow: auto;
}

.markdown-preview {
  line-height: 1.8;
  color: #374151;
}

.markdown-preview h1,
.markdown-preview h2,
.markdown-preview h3,
.markdown-preview h4,
.markdown-preview h5,
.markdown-preview h6 {
  font-weight: 600;
  margin-top: 1.5rem;
  margin-bottom: 0.75rem;
  color: #1F2937;
}

.markdown-preview h1 {
  font-size: 2rem;
}

.markdown-preview h2 {
  font-size: 1.75rem;
}

.markdown-preview h3 {
  font-size: 1.5rem;
}

.markdown-preview p {
  margin-bottom: 1rem;
}

.markdown-preview code {
  background: #F3F4F6;
  color: #EF4444;
  padding: 0.25rem 0.5rem;
  border-radius: 4px;
  font-family: 'Courier New', monospace;
  font-size: 0.875rem;
}

.markdown-preview pre {
  background: #1F2937;
  color: #F9FAFB;
  padding: 1.5rem;
  border-radius: 8px;
  overflow-x: auto;
  margin: 1rem 0;
}

.markdown-preview pre code {
  background: transparent;
  color: inherit;
  padding: 0;
}

.category-search-wrapper {
  position: relative;
}

.search-input-container {
  position: relative;
  display: flex;
  align-items: center;
  width: 100%;
}

.search-icon {
  position: absolute;
  left: 1rem;
  color: #9CA3AF;
  pointer-events: none;
}

.category-search-input {
  width: 100%;
  padding: 0.75rem 1rem 0.75rem 2.75rem;
  border: 1px solid #D1D5DB;
  border-radius: 8px;
  font-size: 0.875rem;
  transition: all 0.2s ease-in-out;
  font-family: inherit;
}

.category-search-input:focus {
  outline: none;
  border-color: #3B82F6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.category-search-input::placeholder {
  color: #9CA3AF;
}

.clear-btn {
  position: absolute;
  right: 0.75rem;
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 28px;
  height: 28px;
  padding: 0;
  background: transparent;
  border: none;
  color: #9CA3AF;
  cursor: pointer;
  border-radius: 4px;
  transition: all 0.2s ease-in-out;
}

.clear-btn:hover {
  background-color: #F3F4F6;
  color: #6B7280;
}

.clear-btn:active {
  transform: scale(0.95);
}

.category-dropdown {
  position: absolute;
  top: calc(100% + 0.5rem);
  left: 0;
  right: 0;
  max-height: 320px;
  overflow-y: auto;
  background: white;
  border: 1px solid #E5E7EB;
  border-radius: 8px;
  box-shadow: 0 10px 15px -3px rgba(0, 0, 0, 0.1), 0 4px 6px -2px rgba(0, 0, 0, 0.05);
  z-index: 100;
  animation: slideDown 0.2s ease-out;
}

.tags-dropdown {
  position: absolute;
  top: calc(100% + 0.5rem);
  left: 0;
  right: 0;
  max-height: 320px;
  overflow-y: auto;
  background: white;
  border: 1px solid #E5E7EB;
  border-radius: 8px;
  box-shadow: 0 10px 15px -3px rgba(0, 0, 0, 0.1), 0 4px 6px -2px rgba(0, 0, 0, 0.05);
  z-index: 100;
  animation: slideDown 0.2s ease-out;
}

@keyframes slideDown {
  from {
    opacity: 0;
    transform: translateY(-8px);
  }
  to {
    opacity: 1;
    transform: translateY(0);
  }
}

.category-option {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0.75rem 1rem;
  cursor: pointer;
  transition: all 0.15s ease-in-out;
  font-size: 0.875rem;
  color: #1F2937;
  border-bottom: 1px solid #F3F4F6;
}

.category-option:last-child {
  border-bottom: none;
}

.category-option:hover {
  background-color: #F9FAFB;
  padding-left: 1.25rem;
}

.category-option.selected {
  background-color: #EFF6FF;
  color: #3B82F6;
  font-weight: 500;
}

.category-option.selected:hover {
  background-color: #DBEAFE;
}

.tag-option {
  display: flex;
  align-items: center;
  justify-content: space-between;
  padding: 0.75rem 1rem;
  cursor: pointer;
  transition: all 0.15s ease-in-out;
  font-size: 0.875rem;
  color: #1F2937;
  border-bottom: 1px solid #F3F4F6;
}

.tag-option:last-child {
  border-bottom: none;
}

.tag-option:hover {
  background-color: #F9FAFB;
  padding-left: 1.25rem;
}

.tag-option.selected {
  background-color: #F0FDF4;
  color: #16A34A;
  font-weight: 500;
}

.tag-option.selected:hover {
  background-color: #DCFCEC;
}

.dropdown-empty {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  padding: 2rem 1rem;
  text-align: center;
}

.dropdown-empty svg {
  margin-bottom: 1rem;
}

.dropdown-empty p {
  margin: 0.5rem 0 0.25rem 0;
  color: #6B7280;
  font-size: 0.875rem;
}

.empty-hint {
  font-size: 0.75rem;
  color: #9CA3AF;
}

/* 移动端优化 */
@media (max-width: 768px) {
  .category-search-input {
    padding: 0.875rem 1rem 0.875rem 3rem;
    font-size: 1rem;
  }

  .search-icon {
    left: 1rem;
    width: 20px;
    height: 20px;
  }

  .clear-btn {
    width: 32px;
    height: 32px;
    right: 0.875rem;
  }

  .category-dropdown,
  .tags-dropdown {
    max-height: 400px;
  }

  .category-option,
  .tag-option {
    padding: 1rem;
    font-size: 1rem;
  }

  .dropdown-empty {
    padding: 2.5rem 1.5rem;
  }
}

@media (max-width: 480px) {
  .category-search-input {
    padding: 1rem 1rem 1rem 3.5rem;
    font-size: 1.125rem;
  }

  .search-icon {
    left: 1.25rem;
    width: 22px;
    height: 22px;
  }

  .clear-btn {
    width: 36px;
    height: 36px;
    right: 1rem;
  }

  .category-dropdown {
    max-height: 350px;
  }

  .category-option {
    padding: 1.125rem;
  }

  .dropdown-empty {
    padding: 3rem 1.5rem;
  }

  .dropdown-empty p {
    font-size: 1rem;
  }
}

.selected-category {
  display: flex;
  align-items: center;
  gap: 0.5rem;
  padding: 0.5rem 0.75rem;
  background: #EFF6FF;
  border: 1px solid #BFDBFE;
  border-radius: 6px;
}

.category-tag {
  display: inline-block;
  background: #3B82F6;
  color: white;
  padding: 0.25rem 0.75rem;
  border-radius: 9999px;
  font-size: 0.875rem;
  font-weight: 500;
}

.remove-category {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 20px;
  height: 20px;
  padding: 0;
  background: transparent;
  border: none;
  color: #6B7280;
  cursor: pointer;
  transition: all 0.2s ease-in-out;
}

.remove-category:hover {
  color: #EF4444;
}

.tags-search-wrapper {
  position: relative;
  margin-bottom: 1rem;
}

.tags-search-input {
  width: 100%;
  padding: 0.75rem 1rem 0.75rem 2.75rem;
  border: 1px solid #D1D5DB;
  border-radius: 8px;
  font-size: 0.875rem;
  transition: all 0.2s ease-in-out;
  font-family: inherit;
}

.tags-search-input:focus {
  outline: none;
  border-color: #3B82F6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.tags-search-input::placeholder {
  color: #9CA3AF;
}

.selected-tags {
  display: flex;
  flex-wrap: wrap;
  gap: 0.5rem;
  margin-top: 0.5rem;
}

.selected-tag {
  display: inline-flex;
  align-items: center;
  gap: 0.5rem;
  padding: 0.375rem 0.75rem;
  background: #ECFDF5;
  border: 1px solid #A7F3D0;
  border-radius: 9999px;
  font-size: 0.875rem;
  color: #059669;
  font-weight: 500;
  transition: all 0.2s ease-in-out;
}

.selected-tag:hover {
  background: #D1FAE5;
}

.remove-tag {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 18px;
  height: 18px;
  padding: 0;
  background: transparent;
  border: none;
  color: #059669;
  cursor: pointer;
  border-radius: 4px;
  transition: all 0.2s ease-in-out;
}

.remove-tag:hover {
  background: #ECFDF5;
  color: #DC2626;
}

.form-actions {
  display: flex;
  gap: 1rem;
  margin-top: 2rem;
}

.submit-btn {
  flex: 1;
  background-color: #3B82F6;
  color: white;
  padding: 1rem 2rem;
  border: none;
  border-radius: 8px;
  font-size: 1rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease-in-out;
}

.submit-btn:hover:not(:disabled) {
  background-color: #1D4ED8;
  transform: translateY(-2px);
}

.submit-btn:active:not(:disabled) {
  transform: translateY(0);
}

.submit-btn:disabled {
  opacity: 0.6;
  cursor: not-allowed;
}

.cancel-btn {
  flex: 1;
  background-color: #F3F4F6;
  color: #1F2937;
  padding: 1rem 2rem;
  border: 1px solid #D1D5DB;
  border-radius: 8px;
  font-size: 1rem;
  font-weight: 500;
  cursor: pointer;
  transition: all 0.2s ease-in-out;
}

.cancel-btn:hover:not(:disabled) {
  background-color: #E5E7EB;
  border-color: #9CA3AF;
}

.cancel-btn:disabled {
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
  margin-right: 0.5rem;
}

@keyframes spin {
  to {
    transform: rotate(360deg);
  }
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

@media (max-width: 1024px) {
  .form-row {
    grid-template-columns: 1fr;
  }

  .form-group-edit,
  .form-group-category {
    grid-column: 1;
  }

  .editor-wrapper,
  .preview-wrapper {
    min-height: 400px;
  }
}

@media (max-width: 768px) {
  .article-form {
    padding: 1.5rem 1rem;
  }

  .form-title {
    font-size: 1.75rem;
  }

  .form-container {
    padding: 1.5rem;
  }

  .form-actions {
    flex-direction: column;
  }

  .submit-btn,
  .cancel-btn {
    width: 100%;
  }
}
</style>
