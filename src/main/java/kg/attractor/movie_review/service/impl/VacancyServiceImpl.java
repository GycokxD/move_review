package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.dao.VacancyDao;
import kg.attractor.movie_review.model.RespondedApplicant;
import kg.attractor.movie_review.model.Vacancy;
import kg.attractor.movie_review.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VacancyServiceImpl implements VacancyService {
    private final VacancyDao vacancyDao;

    @Override
    public List<Vacancy> getAllVacancies() {
        return vacancyDao.getAllVacancies();
    }

    @Override
    public List<Vacancy> getVacanciesByCategory(int categoryId) {
        return vacancyDao.getVacanciesByCategory(categoryId);
    }

    @Override
    public List<Vacancy> getVacanciesByUserId(int userId) {
        return vacancyDao.getVacanciesByUserId(userId);
    }

    @Override
    public List<RespondedApplicant> getRespondedApplicantsByVacancyId(int vacancyId) {
        return vacancyDao.getRespondedApplicantsByVacancyId(vacancyId);
    }
}