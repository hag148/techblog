import { Article, ArticleWithCategory } from '../types/article'
import { Tag } from '../types/tag'
import apiClient from './apiClient'

class ArticleService {
  async getAllArticles(): Promise<ArticleWithCategory[]> {
    try {
      const articles = await apiClient.get<Article[]>('/articles')
      return articles.map(article => ({
        ...article,
        categoryName: article.categoryName || ''
      }))
    } catch (error) {
      console.error('Failed to get all articles:', error)
      return []
    }
  }

  async getArticleById(id: number): Promise<ArticleWithCategory | null> {
    try {
      const article = await apiClient.get<Article>(`/articles/${id}`)
      return {
        ...article,
        categoryName: article.categoryName || ''
      }
    } catch (error) {
      console.error('Failed to get article:', error)
      return null
    }
  }

  async createArticle(article: Article): Promise<Article | null> {
    try {
      const createdArticle = await apiClient.post<Article>('/articles', article)
      return createdArticle
    } catch (error) {
      console.error('Failed to create article:', error)
      return null
    }
  }

  async updateArticle(id: number, article: Article): Promise<boolean> {
    try {
      await apiClient.put(`/articles/${id}`, article)
      return true
    } catch (error) {
      console.error('Failed to update article:', error)
      return false
    }
  }

  async deleteArticle(id: number): Promise<boolean> {
    try {
      await apiClient.delete(`/articles/${id}`)
      return true
    } catch (error) {
      console.error('Failed to delete article:', error)
      return false
    }
  }

  async searchArticles(keyword: string): Promise<ArticleWithCategory[]> {
    try {
      const articles = await apiClient.get<Article[]>(`/articles/search?keyword=${keyword}`)
      return articles.map(article => ({
        ...article,
        categoryName: article.categoryName || ''
      }))
    } catch (error) {
      console.error('Failed to search articles:', error)
      return []
    }
  }

  async getArticlesByCategory(categoryId: number): Promise<ArticleWithCategory[]> {
    try {
      const articles = await apiClient.get<Article[]>(`/articles/category/${categoryId}`)
      return articles.map(article => ({
        ...article,
        categoryName: article.categoryName || ''
      }))
    } catch (error) {
      console.error('Failed to get articles by category:', error)
      return []
    }
  }

  async batchDeleteArticles(articleIds: number[]): Promise<boolean> {
    try {
      await apiClient.delete('/articles/batch', { data: articleIds })
      return true
    } catch (error) {
      console.error('Failed to batch delete articles:', error)
      return false
    }
  }

  async getArticlesByTag(tagId: number): Promise<ArticleWithCategory[]> {
    try {
      const articles = await apiClient.get<Article[]>(`/articles/tag/${tagId}`)
      return articles.map(article => ({
        ...article,
        categoryName: article.categoryName || ''
      }))
    } catch (error) {
      console.error('Failed to get articles by tag:', error)
      return []
    }
  }
}

export default new ArticleService()