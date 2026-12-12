
package com.blogapp.BlogApp.repository;

import com.blogapp.BlogApp.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {

}
