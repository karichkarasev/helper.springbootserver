package com.sandwich.helper.models.categories;

import com.sandwich.helper.models.categories.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository
        extends JpaRepository<Category, Long> {
}