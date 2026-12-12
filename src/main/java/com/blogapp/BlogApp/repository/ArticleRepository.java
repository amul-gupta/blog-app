
package com.blogapp.BlogApp.repository;

import com.blogapp.BlogApp.entity.Article;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    List<Article> findByTitleContainingIgnoreCase(String title);
    
    List<Article> findByCategory_Id(Long categoryId);
}
