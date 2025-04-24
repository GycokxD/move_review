package kg.attractor.movie_review.service;

import jakarta.transaction.Transactional;
import kg.attractor.movie_review.model.Resume;

import java.util.List;

public interface ApplicationService {
    @Transactional
    void applyToVacancy(int resumeId, int vacancyId, String userEmail);

    @Transactional()
    List<Resume> getUserResumes(String email);
}
