package kg.attractor.movie_review.dao;

import kg.attractor.movie_review.dao.mapper.RespondedApplicantMapper;
import kg.attractor.movie_review.dao.mapper.VacancyMapper;
import kg.attractor.movie_review.model.RespondedApplicant;
import kg.attractor.movie_review.model.Vacancy;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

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

    public List<RespondedApplicant> getRespondedApplicantsByUserId(int userId) {
        String sql = "SELECT * FROM responded_applicants WHERE resume_id IN (SELECT id FROM resumes WHERE applicant_id = ?)";
        return jdbcTemplate.query(sql, new RespondedApplicantMapper(), userId);
    }

    public List<RespondedApplicant> getRespondedApplicantsByVacancyId(int vacancyId) {
        String sql = "SELECT * FROM responded_applicants WHERE vacancy_id = ?";
        return jdbcTemplate.query(sql, new RespondedApplicantMapper(), vacancyId);
    }

    public Optional<Vacancy> getVacancyById(int id) {
        String sql = "SELECT * FROM vacancies WHERE id = ?";
        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new VacancyMapper(), id)
                )
        );
    }

    public List<Vacancy> getVacanciesByIds(List<Integer> vacancyIds) {
        if (vacancyIds.isEmpty()) {
            return Collections.emptyList();
        }

        String sql = "SELECT * FROM vacancies WHERE id IN (" + String.join(",", vacancyIds.stream().map(String::valueOf).collect(Collectors.toList())) + ")";
        return jdbcTemplate.query(sql, new VacancyMapper());
    }

    public List<Vacancy> getVacanciesByAuthor(int authorId) {
        String sql = "SELECT * FROM vacancies WHERE author_id = ?";
        return jdbcTemplate.query(sql, new VacancyMapper(), authorId);
    }

    public List<Vacancy> getActiveVacancies(boolean isActive) {
        String sql = "SELECT * FROM vacancies WHERE is_active = ?";
        return jdbcTemplate.query(sql, new VacancyMapper(), isActive);
    }

    public int createVacancy(Vacancy vacancy) {
        String sql = "INSERT INTO vacancies (name, description, category_id, salary, exp_from, exp_to, is_active, author_id, created_date) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, vacancy.getName());
            ps.setString(2, vacancy.getDescription());
            ps.setInt(3, vacancy.getCategoryId());
            ps.setInt(4, vacancy.getSalary());
            ps.setInt(5, vacancy.getExpFrom());
            ps.setInt(6, vacancy.getExpTo());
            ps.setBoolean(7, vacancy.isActive());
            ps.setInt(8, vacancy.getAuthorId());
            ps.setObject(9, vacancy.getCreatedDate());
            return ps;
        }, keyHolder);

        return Objects.requireNonNull(keyHolder.getKey()).intValue();
    }

    public void updateVacancy(Vacancy vacancy) {
        String sql = "UPDATE vacancies SET name = ?, description = ?, category_id = ?, salary = ?, " +
                "exp_from = ?, exp_to = ?, is_active = ?, update_time = ? WHERE id = ?";

        jdbcTemplate.update(sql,
                vacancy.getName(),
                vacancy.getDescription(),
                vacancy.getCategoryId(),
                vacancy.getSalary(),
                vacancy.getExpFrom(),
                vacancy.getExpTo(),
                vacancy.isActive(),
                vacancy.getUpdatedTime(),
                vacancy.getId());
    }

    public void deleteVacancy(int id) {
        String sql = "DELETE FROM vacancies WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    public void toggleVacancyStatus(int id, boolean isActive) {
        String sql = "UPDATE vacancies SET is_active = ? WHERE id = ?";
        jdbcTemplate.update(sql, isActive, id);
    }
}