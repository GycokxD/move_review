package kg.attractor.movie_review.repositories;

import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.WorkExperienceInfo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WorkExperienceRepository extends JpaRepository<WorkExperienceInfo, Integer> {
    void deleteByResume(Resume resume);
}
