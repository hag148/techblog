import { Tag } from '../types/tag'
import apiClient from './apiClient'

class TagService {
  async getAllTags(): Promise<Tag[]> {
    try {
      const tags = await apiClient.get<Tag[]>('/tags')
      return tags.map(tag => ({
        ...tag,
        id: tag.id ? Number(tag.id) : undefined,
        createdAt: tag.createdAt ? new Date(tag.createdAt) : undefined
      }))
    } catch (error) {
      console.error('Failed to get all tags:', error)
      return []
    }
  }

  async getTagById(id: number): Promise<Tag | null> {
    try {
      const tag = await apiClient.get<Tag>(`/tags/${id}`)
      return {
        ...tag,
        id: tag.id ? Number(tag.id) : undefined,
        createdAt: tag.createdAt ? new Date(tag.createdAt) : undefined
      }
    } catch (error) {
      console.error('Failed to get tag:', error)
      return null
    }
  }

  async createTag(tag: Tag): Promise<Tag | null> {
    try {
      const createdTag = await apiClient.post<Tag>('/tags', tag)
      return {
        ...createdTag,
        id: createdTag.id ? Number(createdTag.id) : undefined,
        createdAt: createdTag.createdAt ? new Date(createdTag.createdAt) : undefined
      }
    } catch (error) {
      console.error('Failed to create tag:', error)
      return null
    }
  }

  async updateTag(id: number, tag: Tag): Promise<Tag | null> {
    try {
      const updatedTag = await apiClient.put<Tag>(`/tags/${id}`, tag)
      return {
        ...updatedTag,
        id: updatedTag.id ? Number(updatedTag.id) : undefined,
        createdAt: updatedTag.createdAt ? new Date(updatedTag.createdAt) : undefined
      }
    } catch (error) {
      console.error('Failed to update tag:', error)
      return null
    }
  }

  async deleteTag(id: number): Promise<boolean> {
    try {
      await apiClient.delete(`/tags/${id}`)
      return true
    } catch (error) {
      console.error('Failed to delete tag:', error)
      return false
    }
  }

  async getArticlesByTag(tagId: number): Promise<any[]> {
    try {
      const articles = await apiClient.get<any[]>(`/tags/${tagId}/articles`)
      return articles
    } catch (error) {
      console.error('Failed to get articles by tag:', error)
      return []
    }
  }

  async searchTags(tagName: string): Promise<Tag[]> {
    try {
      const tags = await apiClient.get<Tag[]>(`/tags/search?tagName=${tagName}`)
      return tags.map(tag => ({
        ...tag,
        id: tag.id ? Number(tag.id) : undefined,
        createdAt: tag.createdAt ? new Date(tag.createdAt) : undefined
      }))
    } catch (error) {
      console.error('Failed to search tags:', error)
      return []
    }
  }
}

export default new TagService()
