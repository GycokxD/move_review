package kg.attractor.movie_review.repositories;

import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.Resume;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface EducationRepository extends JpaRepository<EducationInfo, Integer> {
    void deleteByResume(Resume resume);
}
