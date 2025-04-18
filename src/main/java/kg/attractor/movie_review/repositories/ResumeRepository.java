package kg.attractor.movie_review.repositories;

import kg.attractor.movie_review.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Integer> {
    List<Resume> findAllByCategory(Category category);

    List<Resume> findAllByApplicant(User applicant);

    List<Resume> getResumeById(int userId);

    @Query(value = "SELECT * FROM education_info WHERE resume_id = ?", nativeQuery = true)
    List<EducationInfo> getEducationByResumeId(Integer id);

    @Query(value = "SELECT * FROM work_experience_info WHERE resume_id = ?", nativeQuery = true)
    List<WorkExperienceInfo> getWorkExperienceByResumeId(Integer id);
}
