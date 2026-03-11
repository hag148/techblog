package com.techblog.backend.service;

import com.techblog.backend.entity.Article;
import com.techblog.backend.entity.Tag;
import com.techblog.backend.repository.ArticleRepository;
import com.techblog.backend.repository.TagRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class TagService {
    @Autowired
    private TagRepository tagRepository;

    @Autowired
    private ArticleRepository articleRepository;

    public List<Tag> getAllTags() {
        return tagRepository.findAll();
    }

    public Optional<Tag> getTagById(Long id) {
        return tagRepository.findById(id);
    }

    public Tag createTag(Tag tag) {
        // 检查标签名是否已存在
        Optional<Tag> existingTag = tagRepository.findByName(tag.getName());
        if (existingTag.isPresent()) {
            throw new RuntimeException("标签已存在: " + tag.getName());
        }
        return tagRepository.save(tag);
    }

    public Tag updateTag(Long id, Tag tagDetails) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("标签不存在"));

        // 检查标签名是否被其他标签使用
        Optional<Tag> existingTag = tagRepository.findByName(tagDetails.getName());
        if (existingTag.isPresent() && !existingTag.get().getId().equals(id)) {
            throw new RuntimeException("标签名已被使用: " + tagDetails.getName());
        }

        tag.setName(tagDetails.getName());
        return tagRepository.save(tag);
    }

    public void deleteTag(Long id) {
        Tag tag = tagRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("标签不存在"));
        tagRepository.delete(tag);
    }

    public List<Article> getArticlesByTag(Long tagId) {
        return articleRepository.findByTags_Id(tagId);
    }

    public List<Article> searchArticlesByTagName(String tagName) {
        List<Tag> tags = tagRepository.findByNameContainingIgnoreCase(tagName);
        List<Article> articles = new ArrayList<>();

        for (Tag tag : tags) {
            articles.addAll(getArticlesByTag(tag.getId()));
        }

        return articles;
    }
}
