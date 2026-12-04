package com.sandwich.helper.models.categories;

import com.sandwich.helper.models.categories.Category;
import com.sandwich.helper.models.volunteers.Volunteer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface CategoryRepository
        extends JpaRepository<Category, Long> {

    @Query(value = "INSERT INTO categories (id, name) VALUES (:id, :name)", nativeQuery = true)
    void setCategory(@Param("id") int id, @Param("name") String name);
}