package kg.attractor.movie_review.service;

import kg.attractor.movie_review.model.RespondedApplicant;
import kg.attractor.movie_review.model.Vacancy;

import java.util.List;

public interface VacancyService {
    List<Vacancy> getAllVacancies();
    List<Vacancy> getVacanciesByCategory(int categoryId);
    List<Vacancy> getVacanciesByUserId(int userId);
    List<RespondedApplicant> getRespondedApplicantsByVacancyId(int vacancyId);
}