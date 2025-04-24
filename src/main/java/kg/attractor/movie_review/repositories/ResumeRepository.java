package kg.attractor.movie_review.repositories;

import kg.attractor.movie_review.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Integer> {
    List<Resume> findAllByCategory(Category category);

    List<Resume> findAllByApplicant(User applicant);

    List<Resume> findByApplicant(User applicant);

    Optional<Resume> findByIdAndApplicant(int id, User applicant);
}
