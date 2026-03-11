export interface Category {
  id?: number
  name: string
  createdAt?: Date
}

export interface CategoryWithArticleCount extends Category {
  articleCount?: number
}