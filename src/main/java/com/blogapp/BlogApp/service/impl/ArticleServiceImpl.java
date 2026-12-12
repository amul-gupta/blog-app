package com.blogapp.BlogApp.service.impl;

import com.blogapp.BlogApp.dto.request.ArticleRequest;
import com.blogapp.BlogApp.dto.response.ArticleResponse;
import com.blogapp.BlogApp.entity.Article;
import com.blogapp.BlogApp.entity.Category;
import com.blogapp.BlogApp.entity.User;
import com.blogapp.BlogApp.exception.ResourceNotFoundException;
import com.blogapp.BlogApp.repository.ArticleRepository;
import com.blogapp.BlogApp.repository.CategoryRepository;
import com.blogapp.BlogApp.repository.UserRepository;
import com.blogapp.BlogApp.service.ArticleService;

import lombok.RequiredArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ArticleServiceImpl implements ArticleService {

    private final ArticleRepository articleRepository;
    private final CategoryRepository categoryRepository;
    private final UserRepository userRepository;

    // 1. Create
    @Override
    public ArticleResponse createArticle(ArticleRequest request) {

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + request.getCategoryId()
                ));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + request.getUserId()
                ));

        Article article = new Article();

        article.setTitle(request.getTitle());
        article.setDescription(request.getDescription());
        article.setContent(request.getContent());
        article.setCategory(category);
        article.setUser(user);

        Article savedArticle = articleRepository.save(article);

        return mapToResponse(savedArticle);
    }

    // 2. Update
    @Override
    public ArticleResponse updateArticle(Long id, ArticleRequest request) {

        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Article not found with id: " + id
                ));

        Category category = categoryRepository.findById(request.getCategoryId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Category not found with id: " + request.getCategoryId()
                ));

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "User not found with id: " + request.getUserId()
                ));

        article.setTitle(request.getTitle());
        article.setDescription(request.getDescription());
        article.setContent(request.getContent());
        article.setCategory(category);
        article.setUser(user);

        Article updatedArticle = articleRepository.save(article);

        return mapToResponse(updatedArticle);
    }

    // 3. Delete
    @Override
    public void deleteArticle(Long id) {

        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Article not found with id: " + id
                ));

        articleRepository.delete(article);
    }

    // 4. Get All
    @Override
    @Transactional(readOnly = true)
    public List<ArticleResponse> getAllArticles() {

        return articleRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    // 5. Get Single
    @Override
    @Transactional(readOnly = true)
    public ArticleResponse getArticleById(Long id) {

        Article article = articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Article not found with id: " + id
                ));

        return mapToResponse(article);
    }

    // Entity to DTO conversion
    private ArticleResponse mapToResponse(Article article) {

        return new ArticleResponse(
                article.getId(),
                article.getTitle(),
                article.getDescription(),
                article.getContent(),
                article.getCategory().getId(),
                article.getCategory().getName(),
                article.getUser().getId(),
                article.getUser().getName(),
                article.getCreatedAt(),
                article.getUpdatedAt()
        );
    }
}