package kg.attractor.movie_review.dao;

import kg.attractor.movie_review.dao.mapper.ResumeMapper;
import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.WorkExperienceInfo;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.support.DataAccessUtils;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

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

    public Optional<Resume> getResumeById(int id) {
        String sql = "select * from RESUMES where id = ?";
        return Optional.ofNullable(
                DataAccessUtils.singleResult(
                        jdbcTemplate.query(sql, new ResumeMapper(), id)
                )
        );
    }

    public int createResume(Resume resume) {
        String sql = "INSERT INTO resumes (applicant_id, name, category_id, salary, is_active, created_date, UPDATE_TIME) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, resume.getApplicantId());
            ps.setString(2, resume.getName());
            ps.setInt(3, resume.getCategoryId());
            ps.setInt(4, resume.getSalary());
            ps.setBoolean(5, resume.isActive());
            ps.setObject(6, resume.getCreatedDate());
            ps.setObject(7, resume.getUpdatedTime());
            return ps;
        }, keyHolder);

        return Objects.requireNonNull(keyHolder.getKey()).intValue();
    }

    public void updateResume(Resume resume) {
        String sql = "UPDATE resumes SET name = ?, category_id = ?, salary = ?, is_active = ?, update_time = ? " +
                "WHERE id = ?";
        jdbcTemplate.update(sql,
                resume.getName(),
                resume.getCategoryId(),
                resume.getSalary(),
                resume.isActive(),
                resume.getUpdatedTime(),
                resume.getId());
    }

    public void deleteResume(int id) {
        String deleteEducationSql = "DELETE FROM education_info WHERE resume_id = ?";
        jdbcTemplate.update(deleteEducationSql, id);

        String deleteWorkExperienceSql = "DELETE FROM work_experience_info WHERE resume_id = ?";
        jdbcTemplate.update(deleteWorkExperienceSql, id);

        String deleteResumeSql = "DELETE FROM resumes WHERE id = ?";
        jdbcTemplate.update(deleteResumeSql, id);
    }

    public void addEducationInfo(EducationInfo educationInfo) {
        String sql = "INSERT INTO education_info (resume_id, institution, program, start_date, end_date, degree) " +
                "VALUES (?, ?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                educationInfo.getResumeId(),
                educationInfo.getInstitution(),
                educationInfo.getProgram(),
                educationInfo.getStartDate(),
                educationInfo.getEndDate(),
                educationInfo.getDegree());
    }

    public void addWorkExperience(WorkExperienceInfo experience) {
        String sql = "INSERT INTO work_experience_info (resume_id, years, company_name, position, responsibilities) " +
                "VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql,
                experience.getResumeId(),
                experience.getYears(),
                experience.getCompanyName(),
                experience.getPosition(),
                experience.getResponsibilities());
    }

    public List<EducationInfo> getEducationByResumeId(int resumeId) {
        String sql = "SELECT * FROM education_info WHERE resume_id = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            EducationInfo info = new EducationInfo();
            info.setId(rs.getInt("id"));
            info.setResumeId(rs.getInt("resume_id"));
            info.setInstitution(rs.getString("institution"));
            info.setProgram(rs.getString("program"));
            info.setStartDate(rs.getDate("start_date"));
            info.setEndDate(rs.getDate("end_date"));
            info.setDegree(rs.getString("degree"));
            return info;
        }, resumeId);
    }

    public List<WorkExperienceInfo> getWorkExperienceByResumeId(int resumeId) {
        String sql = "SELECT * FROM work_experience_info WHERE resume_id = ?";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            WorkExperienceInfo exp = new WorkExperienceInfo();
            exp.setId(rs.getInt("id"));
            exp.setResumeId(rs.getInt("resume_id"));
            exp.setYears(rs.getInt("years"));
            exp.setCompanyName(rs.getString("company_name"));
            exp.setPosition(rs.getString("position"));
            exp.setResponsibilities(rs.getString("responsibilities"));
            return exp;
        }, resumeId);
    }

    public List<Resume> getAllResumes() {
        String sql = "SELECT * FROM resumes";
        return jdbcTemplate.query(sql, new ResumeMapper());
    }

    public void deleteEducationByResumeId(int resumeId) {
        String sql = "DELETE FROM education_info WHERE resume_id = ?";
        jdbcTemplate.update(sql, resumeId);
    }

    public void deleteWorkExperienceByResumeId(int resumeId) {
        String sql = "DELETE FROM work_experience_info WHERE resume_id = ?";
        jdbcTemplate.update(sql, resumeId);
    }
}