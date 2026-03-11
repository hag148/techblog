<template>
  <div class="comment-system">
    <h2 class="section-title">评论系统</h2>
    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="comments.length === 0" class="empty">暂无评论</div>
    <div v-else class="comments-list">
      <div v-for="comment in comments" :key="comment.id" class="comment-card">
        <div class="comment-header">
          <div class="comment-author-info">
            <div class="comment-avatar">
              <svg xmlns="http://www.w3.org/2000/svg" width="24" height="24" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
                <path d="M20 21v-2a4 4 0 0 0-4-4H8a4 4 0 0 0-4 4v2"></path>
                <circle cx="12" cy="7" r="4"></circle>
              </svg>
            </div>
            <span class="comment-author">{{ comment.author }}</span>
          </div>
          <span class="comment-date">{{ formatDate(comment.createdAt) }}</span>
        </div>
        <div class="comment-content">{{ comment.content }}</div>
        <button @click="deleteComment(comment.id)" class="delete-btn" :disabled="loading">
          <svg xmlns="http://www.w3.org/2000/svg" width="14" height="14" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" stroke-linecap="round" stroke-linejoin="round">
            <polyline points="3 6 5 6 21 6"></polyline>
            <path d="M19 6v14a2 2 0 0 1-2 2H7a2 2 0 0 1-2-2V6m3 0V4a2 2 0 0 1 2-2h4a2 2 0 0 1 2 2v2"></path>
          </svg>
          删除
        </button>
      </div>
    </div>
    <div class="add-comment">
      <div class="form-group">
        <label for="author">昵称</label>
        <input
          id="author"
          v-model="newComment.author"
          placeholder="请输入您的昵称"
          required
        />
      </div>
      <div class="form-group">
        <label for="content">评论内容</label>
        <textarea
          id="content"
          v-model="newComment.content"
          placeholder="请输入评论内容..."
          rows="4"
          required
        ></textarea>
      </div>
      <button @click="addComment" class="submit-btn" :disabled="!newComment.author.trim() || !newComment.content.trim() || loading">
        <span v-if="loading" class="loading-spinner"></span>
        {{ loading ? '发表中...' : '发表评论' }}
      </button>
    </div>
    <div v-if="message" :class="['message', messageType]">
      {{ message }}
    </div>
  </div>
</template>

<script lang="ts">
import { defineComponent } from 'vue'
import CommentService from '../services/commentService'

export default defineComponent({
  name: 'CommentSystem',
  data() {
    return {
      comments: [] as any[],
      newComment: {
        author: '',
        content: ''
      },
      loading: false,
      message: '',
      messageType: 'success' as 'success' | 'error'
    }
  },
  async mounted() {
    await this.loadComments()
  },
  methods: {
    async loadComments() {
      this.loading = true
      try {
        this.comments = await CommentService.getComments()
      } catch (error) {
        console.error('Failed to load comments:', error)
        this.showMessage('加载评论失败', 'error')
      } finally {
        this.loading = false
      }
    },
    async addComment() {
      if (!this.newComment.author.trim() || !this.newComment.content.trim()) return

      this.loading = true
      try {
        const success = await CommentService.createComment({
          author: this.newComment.author.trim(),
          content: this.newComment.content.trim()
        })
        if (success) {
          this.showMessage('评论发表成功', 'success')
          this.newComment.author = ''
          this.newComment.content = ''
          await this.loadComments()
        } else {
          this.showMessage('评论发表失败', 'error')
        }
      } catch (error) {
        console.error('Failed to add comment:', error)
        this.showMessage('发表评论失败，请稍后重试', 'error')
      } finally {
        this.loading = false
      }
    },
    async deleteComment(id: number) {
      if (confirm('确定要删除这条评论吗？')) {
        this.loading = true
        try {
          const success = await CommentService.deleteComment(id)
          if (success) {
            this.showMessage('评论删除成功', 'success')
            await this.loadComments()
          } else {
            this.showMessage('评论删除失败', 'error')
          }
        } catch (error) {
          console.error('Failed to delete comment:', error)
          this.showMessage('删除评论失败，请稍后重试', 'error')
        } finally {
          this.loading = false
        }
      }
    },
    formatDate(date: Date | undefined): string {
      if (!date) return ''
      const d = new Date(date)
      return d.toLocaleDateString('zh-CN', {
        year: 'numeric',
        month: '2-digit',
        day: '2-digit',
        hour: '2-digit',
        minute: '2-digit'
      })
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
.comment-system {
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

.comments-list {
  display: flex;
  flex-direction: column;
  gap: 1rem;
  margin-bottom: 2rem;
}

.comment-card {
  background: white;
  border-radius: 8px;
  padding: 1.5rem;
  box-shadow: 0 1px 3px rgba(0, 0, 0, 0.1);
  transition: box-shadow 0.2s ease-in-out, transform 0.2s ease-in-out;
}

.comment-card:hover {
  box-shadow: 0 4px 6px rgba(0, 0, 0, 0.1);
  transform: translateY(-2px);
}

.comment-header {
  display: flex;
  justify-content: space-between;
  align-items: center;
  margin-bottom: 1rem;
}

.comment-author-info {
  display: flex;
  align-items: center;
  gap: 0.75rem;
}

.comment-avatar {
  width: 40px;
  height: 40px;
  background-color: #3B82F6;
  color: white;
  border-radius: 50%;
  display: flex;
  align-items: center;
  justify-content: center;
}

.comment-avatar svg {
  width: 20px;
  height: 20px;
}

.comment-author {
  font-weight: 600;
  color: #1F2937;
  font-size: 1rem;
}

.comment-date {
  color: #6B7280;
  font-size: 0.875rem;
}

.comment-content {
  color: #4B5563;
  line-height: 1.6;
  margin-bottom: 1rem;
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

.add-comment {
  display: flex;
  flex-direction: column;
  gap: 1.5rem;
  max-width: 800px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 0.5rem;
}

label {
  font-weight: 500;
  color: #1F2937;
  font-size: 0.875rem;
}

input, textarea {
  width: 100%;
  padding: 0.75rem;
  border: 1px solid #D1D5DB;
  border-radius: 6px;
  font-size: 1rem;
  transition: all 0.2s ease-in-out;
  font-family: inherit;
}

input:focus, textarea:focus {
  outline: none;
  border-color: #3B82F6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

input::placeholder, textarea::placeholder {
  color: #9CA3AF;
}

textarea {
  resize: vertical;
  min-height: 120px;
}

.submit-btn {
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
  justify-content: center;
  gap: 0.5rem;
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
</style>