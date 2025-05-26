package kg.attractor.movie_review.controller;

import jakarta.validation.Valid;
import kg.attractor.movie_review.dto.VacancyDto;
import kg.attractor.movie_review.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("restVacancies")
@RequestMapping("api/vacancies")
@RequiredArgsConstructor
public class VacancyController {
    private final VacancyService vacancyService;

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

    @PostMapping("add")
    @ResponseStatus(HttpStatus.CREATED)
    public int createVacancy(@RequestBody @Valid VacancyDto vacancyDto) {
        return vacancyService.createVacancy(vacancyDto);
    }

    @PutMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateVacancy(@PathVariable Integer id, @RequestBody @Valid VacancyDto vacancyDto) {
        vacancyDto.setId(id);
        vacancyService.updateVacancy(id, vacancyDto);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVacancy(@PathVariable Integer id) {
        vacancyService.deleteVacancy(id);
    }

    @PatchMapping("/{id}/status")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void toggleStatus(@PathVariable Integer id,
                             @RequestParam Boolean isActive) {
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

    @GetMapping("/filter")
    public List<VacancyDto> filterVacancies(
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "date") String sort,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) Integer salary,
            @RequestParam(required = false) Integer expFrom,
            @RequestParam(required = false) Integer expTo) {
        return vacancyService.filterVacancies(page, 10, sort, categoryId, salary, expFrom, expTo);
    }
}
