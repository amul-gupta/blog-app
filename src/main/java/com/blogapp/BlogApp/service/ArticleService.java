package com.blogapp.BlogApp.service;

import com.blogapp.BlogApp.dto.request.ArticleRequest;
import com.blogapp.BlogApp.dto.response.ArticleResponse;

import java.util.List;

public interface ArticleService {

    // 1. Create
    ArticleResponse createArticle(ArticleRequest request);

    // 2. Update
    ArticleResponse updateArticle(Long id, ArticleRequest request);

    // 3. Delete
    void deleteArticle(Long id);

    // 4. Get All
    List<ArticleResponse> getAllArticles();

    // 5. Get Single
    ArticleResponse getArticleById(Long id);
}