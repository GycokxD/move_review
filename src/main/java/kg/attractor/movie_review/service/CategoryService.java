package kg.attractor.movie_review.service;

import kg.attractor.movie_review.model.Category;

import java.util.List;

public interface CategoryService {
    List<Category> getAllCategories();

    Category getCategoryById(int categoryId);
}
