export interface Article {
  id?: number
  title: string
  content: string
  category?: { id: number, name: string }
  tags?: Array<{ id: number, name: string }>
  createdAt?: Date
  updatedAt?: Date
}

export interface ArticleWithCategory extends Article {
  categoryName?: string
  category?: { id: number, name: string }
}