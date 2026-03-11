package com.techblog.backend.repository;

import com.techblog.backend.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ArticleRepository extends JpaRepository<Article, Long> {
    List<Article> findByCategory_Id(Long categoryId);
    List<Article> findByTitleContainingIgnoreCase(String keyword);
    List<Article> findByContentContainingIgnoreCase(String keyword);
    List<Article> findAllByOrderByCreatedAtDesc();

    // 搜索标题和内容
    @Query("SELECT a FROM Article a WHERE LOWER(a.title) LIKE LOWER(CONCAT('%', :keyword, '%')) OR LOWER(a.content) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Article> searchByTitleOrContent(@Param("keyword") String keyword);

    // 按标签ID查询文章
    List<Article> findByTags_Id(Long tagId);

    // 按标签名称搜索文章
    @Query("SELECT DISTINCT a FROM Article a JOIN a.tags t WHERE LOWER(t.name) LIKE LOWER(CONCAT('%', :tagName, '%'))")
    List<Article> findByTagNameContainingIgnoreCase(@Param("tagName") String tagName);
}
