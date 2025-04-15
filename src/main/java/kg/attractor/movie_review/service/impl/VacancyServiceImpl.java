package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.dao.VacancyDao;
import kg.attractor.movie_review.dto.VacancyDto;
import kg.attractor.movie_review.exceptions.VacancyNotFoundException;
import kg.attractor.movie_review.model.RespondedApplicant;
import kg.attractor.movie_review.model.Vacancy;
import kg.attractor.movie_review.service.VacancyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class VacancyServiceImpl implements VacancyService {
    private final VacancyDao vacancyDao;

    @Override
    public List<VacancyDto> getAllVacancies() {
        return vacancyDao.getAllVacancies().stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<VacancyDto> getVacanciesByCategory(int categoryId) {
        List<Vacancy> vacancies = vacancyDao.getVacanciesByCategory(categoryId);
        if (vacancies.isEmpty()) {
            throw new VacancyNotFoundException();
        }
        return vacancies.stream().map(this::convertToDto).collect(Collectors.toList());
    }

    @Override
    public List<VacancyDto> getVacanciesByUserId(int userId) {
        List<RespondedApplicant> respondedApplicants = vacancyDao.getRespondedApplicantsByUserId(userId);

        if (respondedApplicants.isEmpty()) {
            throw new VacancyNotFoundException();
        }

        List<Integer> vacancyIds = respondedApplicants.stream()
                .map(RespondedApplicant::getVacancyId)
                .distinct()
                .collect(Collectors.toList());

        List<Vacancy> vacancies = vacancyDao.getVacanciesByIds(vacancyIds);

        return vacancies.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public VacancyDto getVacancyById(int id) {
        Vacancy vacancy = vacancyDao.getVacancyById(id)
                .orElseThrow(VacancyNotFoundException::new);
        return convertToDto(vacancy);
    }

    @Override
    public List<VacancyDto> getVacanciesByAuthor(int authorId) {
        return vacancyDao.getVacanciesByAuthor(authorId).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public List<VacancyDto> getActiveVacancies(boolean isActive) {
        return vacancyDao.getActiveVacancies(isActive).stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public int createVacancy(VacancyDto vacancyDto) {
        log.info("Создание вакансии: {}", vacancyDto);

        Vacancy vacancy = new Vacancy();
        vacancy.setName(vacancyDto.getName());
        vacancy.setDescription(vacancyDto.getDescription());
        vacancy.setCategoryId(vacancyDto.getCategoryId());
        vacancy.setSalary(vacancyDto.getSalary());
        vacancy.setExpFrom(vacancyDto.getExpFrom());
        vacancy.setExpTo(vacancyDto.getExpTo());
        vacancy.setActive(vacancyDto.getIsActive() != null ? vacancyDto.getIsActive() : true);
        vacancy.setAuthorId(vacancyDto.getAuthorId());
        vacancy.setCreatedDate(LocalDateTime.now());

        return vacancyDao.createVacancy(vacancy);
    }

    @Override
    public void updateVacancy(int id, VacancyDto vacancyDto) {
        Vacancy existingVacancy = vacancyDao.getVacancyById(id)
                .orElseThrow(VacancyNotFoundException::new);

        existingVacancy.setName(vacancyDto.getName());
        existingVacancy.setDescription(vacancyDto.getDescription());
        existingVacancy.setCategoryId(vacancyDto.getCategoryId());
        existingVacancy.setSalary(vacancyDto.getSalary());
        existingVacancy.setExpFrom(vacancyDto.getExpFrom());
        existingVacancy.setExpTo(vacancyDto.getExpTo());
        existingVacancy.setActive(vacancyDto.getIsActive() != null ? vacancyDto.getIsActive() : true);
        existingVacancy.setUpdatedTime(LocalDateTime.now());

        vacancyDao.updateVacancy(existingVacancy);
    }

    @Override
    public void deleteVacancy(int id) {
        if (vacancyDao.getVacancyById(id).isEmpty()) {
            throw new VacancyNotFoundException();
        }
        vacancyDao.deleteVacancy(id);
    }

    @Override
    public ResponseEntity<?> toggleVacancyStatus(int id, boolean isActive) {
        Vacancy vacancy = vacancyDao.getVacancyById(id)
                .orElseThrow(VacancyNotFoundException::new);
        vacancyDao.toggleVacancyStatus(id, isActive);
        return ResponseEntity.ok("Vacancy status updated successfully");
    }

    private VacancyDto convertToDto(Vacancy vacancy) {
        return VacancyDto.builder()
                .id(vacancy.getId())
                .name(vacancy.getName())
                .description(vacancy.getDescription())
                .categoryId(vacancy.getCategoryId())
                .salary(vacancy.getSalary())
                .expFrom(vacancy.getExpFrom())
                .expTo(vacancy.getExpTo())
                .isActive(vacancy.isActive())
                .authorId(vacancy.getAuthorId())
                .createdDate(vacancy.getCreatedDate())
                .updatedTime(vacancy.getUpdatedTime())
                .build();
    }
}