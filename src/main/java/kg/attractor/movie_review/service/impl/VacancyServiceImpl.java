package kg.attractor.movie_review.service.impl;

import jakarta.transaction.Transactional;
import kg.attractor.movie_review.dto.VacancyDto;
import kg.attractor.movie_review.exceptions.CategoryNotFoundException;
import kg.attractor.movie_review.exceptions.UserNotFoundException;
import kg.attractor.movie_review.exceptions.VacancyNotFoundException;
import kg.attractor.movie_review.model.Category;
import kg.attractor.movie_review.model.User;
import kg.attractor.movie_review.model.Vacancy;
import kg.attractor.movie_review.repositories.VacancyRepository;
import kg.attractor.movie_review.service.CategoryService;
import kg.attractor.movie_review.service.UserService;
import kg.attractor.movie_review.service.VacancyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class VacancyServiceImpl implements VacancyService {
    private final VacancyRepository vacancyRepository;
    @Lazy
    @Autowired
    private CategoryService categoryService;
    @Lazy
    @Autowired
    private UserService userService;

    @Override
    @Transactional
    public List<VacancyDto> getAllVacancies() {
        return vacancyRepository.findAll(Sort.by(Sort.Direction.DESC, "createdDate"))
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public List<VacancyDto> getVacanciesByCategory(int categoryId) {
        Category category = categoryService.getCategoryById(categoryId);
        if (category == null) {
            throw new CategoryNotFoundException();
        }

        return vacancyRepository.findAllByCategory(category)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public List<VacancyDto> getVacanciesByUserId(int userId) {
        return vacancyRepository.findVacanciesByRespondedUser(userId)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public VacancyDto getVacancyById(int id) {
        return vacancyRepository.findById(id)
                .map(this::convertToDto)
                .orElseThrow(VacancyNotFoundException::new);
    }

    @Override
    @Transactional
    public List<VacancyDto> getVacanciesByAuthor(int authorId) {
        User author = userService.getUserEntityById(authorId);
        if (author == null) {
            throw new UserNotFoundException();
        }

        return vacancyRepository.findAllByAuthor(author)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public List<VacancyDto> getActiveVacancies(boolean isActive) {
        return vacancyRepository.findAllByIsActive(isActive)
                .stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }

    @Override
    public int createVacancy(VacancyDto vacancyDto) {
        Category category = categoryService.getCategoryById(vacancyDto.getCategoryId());
        if (category == null) {
            throw new CategoryNotFoundException();
        }

        User author = userService.getUserEntityById(vacancyDto.getAuthorId());
        if (author == null) {
            throw new UserNotFoundException();
        }

        Vacancy vacancy = convertToEntity(vacancyDto, category, author);
        Vacancy savedVacancy = vacancyRepository.save(vacancy);

        return savedVacancy.getId();
    }

    @Override
    public void updateVacancy(int id, VacancyDto vacancyDto) {
        Vacancy existing = vacancyRepository.findById(id)
                .orElseThrow(VacancyNotFoundException::new);

        Category category = categoryService.getCategoryById(vacancyDto.getCategoryId());
        if (category == null) {
            throw new CategoryNotFoundException();
        }

        User author = userService.getUserEntityById(vacancyDto.getAuthorId());
        if (author == null) {
            throw new UserNotFoundException();
        }

        updateEntity(existing, vacancyDto, category, author);
        vacancyRepository.save(existing);
    }

    @Override
    public void deleteVacancy(int id) {
        Vacancy vacancy = vacancyRepository.findById(id)
                .orElseThrow(VacancyNotFoundException::new);

        vacancyRepository.delete(vacancy);
    }

    @Override
    public void toggleVacancyStatus(int id, boolean isActive) {
        Vacancy vacancy = vacancyRepository.findById(id)
                .orElseThrow(VacancyNotFoundException::new);

        vacancy.setActive(isActive);
        vacancyRepository.save(vacancy);
    }

    private VacancyDto convertToDto(Vacancy vacancy) {
        return VacancyDto.builder()
                .id(vacancy.getId())
                .name(vacancy.getName())
                .description(vacancy.getDescription())
                .categoryId(vacancy.getCategory().getId())
                .salary(vacancy.getSalary())
                .expFrom(vacancy.getExpFrom())
                .expTo(vacancy.getExpTo())
                .isActive(vacancy.isActive())
                .authorId(vacancy.getAuthor().getId())
                .createdDate(vacancy.getCreatedDate())
                .updatedTime(vacancy.getUpdatedTime())
                .build();
    }

    private Vacancy convertToEntity(VacancyDto dto, Category category, User author) {
        return Vacancy.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .category(category)
                .salary(dto.getSalary())
                .expFrom(dto.getExpFrom())
                .expTo(dto.getExpTo())
                .isActive(true)
                .author(author)
                .createdDate(LocalDateTime.now())
                .build();
    }

    private void updateEntity(Vacancy vacancy, VacancyDto dto, Category category, User author) {
        vacancy.setName(dto.getName());
        vacancy.setDescription(dto.getDescription());
        vacancy.setCategory(category);
        vacancy.setSalary(dto.getSalary());
        vacancy.setExpFrom(dto.getExpFrom());
        vacancy.setExpTo(dto.getExpTo());
        vacancy.setActive(dto.getIsActive());
        vacancy.setAuthor(author);
        vacancy.setUpdatedTime(LocalDateTime.now());
    }

    @Override
    public List<VacancyDto> getVacancies(int page, int pageSize) {
        Pageable pageable = PageRequest.of(page - 1, pageSize, Sort.by("createdDate").descending());
        return vacancyRepository.findAll(pageable)
                .map(this::convertToDto)
                .getContent();
    }

    @Override
    public int countTotalPages(int pageSize) {
        return (int) Math.ceil((double) vacancyRepository.count() / pageSize);
    }

    @Override
    public int checkPage(Integer page, int pageSize) {
        if (page == null || page < 1) return 1;
        int total = countTotalPages(pageSize);
        return Math.min(page, total);
    }

    @Override
    public List<VacancyDto> getVacanciesSortedByDate(int page, int pageSize) {
        Pageable pageable = PageRequest.of(page - 1, pageSize, Sort.by("createdDate").descending());
        return vacancyRepository.findAll(pageable)
                .map(this::convertToDto)
                .getContent();
    }

    @Override
    public List<VacancyDto> getVacanciesSortedByResponses(int page, int pageSize) {
        return getVacanciesSortedByDate(page, pageSize);
    }

    @Override
    public Vacancy getVacancyEntityById(int id) {
        return vacancyRepository.findById(id)
                .orElseThrow(VacancyNotFoundException::new);
    }

    @Override
    public List<Vacancy> getVacancyEntitiesByAuthor(int authorId) {
        User author = userService.getUserEntityById(authorId);
        return vacancyRepository.findAllByAuthor(author);
    }

    @Transactional
    @Override
    public List<VacancyDto> filterVacancies(Integer page, Integer pageSize, String sort, Integer categoryId, Integer salary, Integer expFrom, Integer expTo) {
        Pageable pageable = "responses".equals(sort) ?
                PageRequest.of(page - 1, pageSize, Sort.by("respondedApplicants.size").descending()) :
                PageRequest.of(page - 1, pageSize, Sort.by("createdDate").descending());

        List<Vacancy> vacancies;
        if (categoryId != null || salary != null || expFrom != null || expTo != null) {
            vacancies = vacancyRepository.findByFilters(categoryId, salary, expFrom, expTo, pageable);
        } else {
            vacancies = vacancyRepository.findAll(pageable).getContent();
        }

        return vacancies.stream()
                .map(this::convertToDto)
                .collect(Collectors.toList());
    }
}