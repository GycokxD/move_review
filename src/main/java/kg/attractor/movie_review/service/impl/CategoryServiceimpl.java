package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.exceptions.CategoryNotFoundException;
import kg.attractor.movie_review.model.Category;
import kg.attractor.movie_review.repositories.CategoryRepository;
import kg.attractor.movie_review.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceimpl implements CategoryService {
    private final CategoryRepository categoryRepository;

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public Category getCategoryById(int categoryId) {
        return categoryRepository.findById(categoryId)
                .orElseThrow(CategoryNotFoundException::new);
    }
}
