import { Comment } from '../types/comment'
import apiClient from './apiClient'

class CommentService {
  async getComments(articleId?: number): Promise<Comment[]> {
    try {
      if (articleId) {
        return await apiClient.get<Comment[]>(`/comments/article/${articleId}`)
      }
      return await apiClient.get<Comment[]>('/comments')
    } catch (error) {
      console.error('Failed to get comments:', error)
      return []
    }
  }

  async createComment(comment: Comment): Promise<Comment | null> {
    try {
      return await apiClient.post<Comment>('/comments', comment)
    } catch (error) {
      console.error('Failed to create comment:', error)
      return null
    }
  }

  async deleteComment(id: number): Promise<boolean> {
    try {
      await apiClient.delete(`/comments/${id}`)
      return true
    } catch (error) {
      console.error('Failed to delete comment:', error)
      return false
    }
  }
}

export default new CommentService()