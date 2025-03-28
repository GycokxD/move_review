package kg.attractor.movie_review.controller;

import kg.attractor.movie_review.dto.VacancyDto;
import kg.attractor.movie_review.model.Vacancy;
import kg.attractor.movie_review.service.UserService;
import kg.attractor.movie_review.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("vacancies")
@RequiredArgsConstructor
public class VacancyController {
    private final VacancyService vacancyService;
    private final UserService userService;

    @GetMapping("{id}")
    public VacancyDto getVacancyById(@PathVariable Integer id) {
        return vacancyService.getVacancyById(id);
    }

    @GetMapping("by-author/{authorId}")
    public List<VacancyDto> getVacanciesByAuthor(@PathVariable Integer authorId) {
        return vacancyService.getVacanciesByAuthor(authorId);
    }

    @GetMapping("active")
    public List<VacancyDto> getActiveVacancies(@RequestParam boolean isActive) {
        return vacancyService.getActiveVacancies(isActive);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public int createVacancy(@RequestBody VacancyDto vacancyDto) {
        return vacancyService.createVacancy(vacancyDto);
    }

    @PutMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateVacancy(@PathVariable Integer id, @RequestBody VacancyDto vacancyDto) {
        vacancyDto.setId(id);
        vacancyService.updateVacancy(id, vacancyDto);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVacancy(@PathVariable Integer id) {
        vacancyService.deleteVacancy(id);
    }

    @PatchMapping("{id}/status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void toggleVacancyStatus(@PathVariable Integer id, @RequestParam boolean isActive) {
        vacancyService.toggleVacancyStatus(id, isActive);
    }

    @GetMapping
    public List<VacancyDto> getAllVacancies() {
        return vacancyService.getAllVacancies();
    }

    @GetMapping("by-category/{categoryId}")
    public List<VacancyDto> getVacanciesByCategory(@PathVariable Integer categoryId) {
        return vacancyService.getVacanciesByCategory(categoryId);
    }

    @GetMapping("by-user/{userId}")
    public List<VacancyDto> getVacanciesByUserId(@PathVariable Integer userId) {
        return vacancyService.getVacanciesByUserId(userId);
    }
}
