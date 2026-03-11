export interface Tag {
  id?: number
  name: string
  createdAt?: Date
}

export interface TagWithArticleCount extends Tag {
  articleCount?: number
}
