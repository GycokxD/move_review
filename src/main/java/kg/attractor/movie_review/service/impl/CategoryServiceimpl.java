package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.dao.CategoryDao;
import kg.attractor.movie_review.model.Category;
import kg.attractor.movie_review.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryServiceimpl implements CategoryService {
    private final CategoryDao categoryDao;

    @Override
    public List<Category> getAllCategories() {
        return categoryDao.getAllCategories();
    }
}
