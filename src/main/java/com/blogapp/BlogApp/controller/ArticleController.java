package com.blogapp.BlogApp.controller;

import com.blogapp.BlogApp.dto.request.ArticleRequest;
import com.blogapp.BlogApp.dto.response.ArticleResponse;
import com.blogapp.BlogApp.service.ArticleService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/articles")
@RequiredArgsConstructor
public class ArticleController {

    private final ArticleService articleService;

    // 1. Create Article
    @PostMapping
    public ResponseEntity<ArticleResponse> createArticle(
            @Valid @RequestBody ArticleRequest request) {

        ArticleResponse response = articleService.createArticle(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    // 2. Update Article
    @PutMapping("/{id}")
    public ResponseEntity<ArticleResponse> updateArticle(
            @PathVariable Long id,
            @Valid @RequestBody ArticleRequest request) {

        ArticleResponse response = articleService.updateArticle(id, request);

        return ResponseEntity.ok(response);
    }

    // 3. Delete Article
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteArticle(@PathVariable Long id) {

        articleService.deleteArticle(id);

        return ResponseEntity.noContent().build();
    }

    // 4. Get All Articles
    @GetMapping
    public ResponseEntity<List<ArticleResponse>> getAllArticles() {

        List<ArticleResponse> response = articleService.getAllArticles();

        return ResponseEntity.ok(response);
    }

    // 5. Get Single Article
    @GetMapping("/{id}")
    public ResponseEntity<ArticleResponse> getArticleById(
            @PathVariable Long id) {

        ArticleResponse response = articleService.getArticleById(id);

        return ResponseEntity.ok(response);
    }
}