package kg.attractor.movie_review.service;

import kg.attractor.movie_review.dto.VacancyDto;
import kg.attractor.movie_review.model.Vacancy;

import java.util.List;

public interface VacancyService {
    List<Vacancy> getAllVacancies();
    List<Vacancy> getVacanciesByCategory(int categoryId);
    List<Vacancy> getVacanciesByUserId(int userId);

    VacancyDto getVacancyById(int id);

    List<VacancyDto> getVacanciesByAuthor(int authorId);

    List<VacancyDto> getActiveVacancies(boolean isActive);

    int createVacancy(VacancyDto vacancyDto);

    void updateVacancy(int id, VacancyDto vacancyDto);

    void deleteVacancy(int id);

    void toggleVacancyStatus(int id, boolean isActive);
}