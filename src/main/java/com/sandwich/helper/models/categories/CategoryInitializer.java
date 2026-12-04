package com.sandwich.helper.models.categories;

import com.sandwich.helper.models.categories.Category;
import com.sandwich.helper.models.categories.CategoryRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class CategoryInitializer {

    @Bean
    public CommandLineRunner initCategories(
            CategoryRepository categoryRepository) {

        return args -> {

            if (categoryRepository.count() == 0) {

                String[] categories = {
                        "Продукты",
                        "Лекарства",
                        "Технология",
                        "Помощь",
                        "Сопровождение",
                        "Другое"
                };

                for (String name : categories) {
                    Category category = new Category();
                    category.setName(name);

                    categoryRepository.save(category);
                }
            }
        };
    }
}
