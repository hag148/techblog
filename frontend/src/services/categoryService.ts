import { Category, CategoryWithArticleCount } from '../types/category'
import apiClient from './apiClient'

class CategoryService {
  async getAllCategories(): Promise<CategoryWithArticleCount[]> {
    try {
      const categories = await apiClient.get<Category[]>('/categories')
      return categories.map(category => ({
        id: category.id ? Number(category.id) : undefined,
        name: category.name,
        createdAt: category.createdAt ? new Date(category.createdAt) : undefined,
        articleCount: 0
      }))
    } catch (error) {
      console.error('Failed to get all categories:', error)
      return []
    }
  }

  async createCategory(category: Category): Promise<Category | null> {
    try {
      return await apiClient.post<Category>('/categories', category)
    } catch (error) {
      console.error('Failed to create category:', error)
      return null
    }
  }

  async deleteCategory(id: number): Promise<boolean> {
    try {
      await apiClient.delete(`/categories/${id}`)
      return true
    } catch (error) {
      console.error('Failed to delete category:', error)
      return false
    }
  }
}

export default new CategoryService()