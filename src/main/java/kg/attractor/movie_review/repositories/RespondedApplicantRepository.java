package kg.attractor.movie_review.repositories;

import kg.attractor.movie_review.model.RespondedApplicant;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.Vacancy;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RespondedApplicantRepository extends JpaRepository<RespondedApplicant, Integer> {
    boolean existsByResumeAndVacancy(Resume resume, Vacancy vacancy);

    List<RespondedApplicant> findByResumeApplicantId(int applicantId);
}
