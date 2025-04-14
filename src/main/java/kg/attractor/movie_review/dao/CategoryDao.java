package kg.attractor.movie_review.dao;

import kg.attractor.movie_review.model.Category;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class CategoryDao {
    private final JdbcTemplate jdbcTemplate;

    public boolean existsById(int id) {
        String sql = "SELECT COUNT(*) FROM categories WHERE id = ?";
        Integer count = jdbcTemplate.queryForObject(sql, Integer.class, id);
        return count != null && count > 0;
    }

    public List<Category> getAllCategories() {
        String sql = "SELECT id, name, parent_id as parentId FROM categories";
        return jdbcTemplate.query(sql, BeanPropertyRowMapper.newInstance(Category.class));
    }
}
