package kg.attractor.movie_review.dao;

import kg.attractor.movie_review.dao.mapper.RespondedApplicantMapper;
import kg.attractor.movie_review.dao.mapper.VacancyMapper;
import kg.attractor.movie_review.model.RespondedApplicant;
import kg.attractor.movie_review.model.Vacancy;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class VacancyDao {
    private final JdbcTemplate jdbcTemplate;

    public List<Vacancy> getAllVacancies() {
        String sql = "SELECT * FROM vacancies";
        return jdbcTemplate.query(sql, new VacancyMapper());
    }

    public List<Vacancy> getVacanciesByCategory(int categoryId) {
        String sql = "SELECT * FROM vacancies WHERE category_id = ?";
        return jdbcTemplate.query(sql, new VacancyMapper(), categoryId);
    }

    public List<Vacancy> getVacanciesByUserId(int userId) {
        String sql = "SELECT * FROM vacancies v " +
                "JOIN responded_applicants ra ON v.id = ra.vacancy_id " +
                "WHERE ra.id = ?";
        return jdbcTemplate.query(sql, new VacancyMapper(), userId);
    }

    public List<RespondedApplicant> getRespondedApplicantsByVacancyId(int vacancyId) {
        String sql = "SELECT * FROM responded_applicants WHERE vacancy_id = ?";
        return jdbcTemplate.query(sql, new RespondedApplicantMapper(), vacancyId);
    }
}