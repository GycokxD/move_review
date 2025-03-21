package kg.attractor.movie_review.dao;

import kg.attractor.movie_review.dao.mapper.ResumeMapper;
import kg.attractor.movie_review.model.Resume;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ResumeDao {
    private final JdbcTemplate jdbcTemplate;

    public List<Resume> getResumesByCategory(int categoryId) {
        String sql = "SELECT * FROM resumes WHERE category_id = ?";
        return jdbcTemplate.query(sql, new ResumeMapper(), categoryId);
    }

    public List<Resume> getResumesByUserId(int userId) {
        String sql = "SELECT * FROM resumes WHERE applicant_id = ?";
        return jdbcTemplate.query(sql, new ResumeMapper(), userId);
    }
}