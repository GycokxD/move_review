package kg.attractor.movie_review.service;

import jakarta.transaction.Transactional;
import kg.attractor.movie_review.dto.VacancyDto;
import kg.attractor.movie_review.model.Vacancy;

import java.util.List;

public interface VacancyService {
    List<VacancyDto> getAllVacancies();
    List<VacancyDto> getVacanciesByCategory(int categoryId);
    List<VacancyDto> getVacanciesByUserId(int userId);

    VacancyDto getVacancyById(int id);

    List<VacancyDto> getVacanciesByAuthor(int authorId);

    List<VacancyDto> getActiveVacancies(boolean isActive);

    int createVacancy(VacancyDto vacancyDto);

    void updateVacancy(int id, VacancyDto vacancyDto);

    void deleteVacancy(int id);

    void  toggleVacancyStatus(int id, boolean isActive);

    List<VacancyDto> getVacancies(int page, int pageSize);

    int countTotalPages(int pageSize);

    int checkPage(Integer page, int pageSize);

    List<VacancyDto> getVacanciesSortedByDate(int page, int pageSize);

    List<VacancyDto> getVacanciesSortedByResponses(int page, int pageSize);

    Vacancy getVacancyEntityById(int id);

    List<Vacancy> getVacancyEntitiesByAuthor(int authorId);

    @Transactional
    List<VacancyDto> filterVacancies(Integer page, Integer pageSize, String sort, Integer categoryId, Integer salary, Integer expFrom, Integer expTo);
}