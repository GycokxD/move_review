package kg.attractor.movie_review.controller;

import kg.attractor.movie_review.model.RespondedApplicant;
import kg.attractor.movie_review.model.Vacancy;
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

    @PostMapping()
    public HttpStatus createVacancy(@RequestBody Vacancy vacancy) {
        //TODO method for creating vacancies
        return HttpStatus.CREATED;
    }

    @PutMapping("{vacancyId}")
    public HttpStatus changeVacancy(@PathVariable("vacancyId") String vacancyId) {
        //TODO changing vacancies
        return HttpStatus.OK;
    }

    @DeleteMapping("{vacancyId}")
    public HttpStatus deleteVacancy(@PathVariable("vacancyId") String vacancyId) {
        //TODO deleting vacancies
        return HttpStatus.OK;
    }

    @GetMapping("active")
    public HttpStatus getActiveVacancies() {
        //TODO showing all vacancies
        return HttpStatus.OK;
    }

    @GetMapping
    public List<Vacancy> getAllVacancies() {
        return vacancyService.getAllVacancies();
    }

    @GetMapping("by-category/{categoryId}")
    public List<Vacancy> getVacanciesByCategory(@PathVariable int categoryId) {
        return vacancyService.getVacanciesByCategory(categoryId);
    }

    @GetMapping("by-user/{userId}")
    public List<Vacancy> getVacanciesByUserId(@PathVariable int userId) {
        return vacancyService.getVacanciesByUserId(userId);
    }

    @GetMapping("{vacancyId}/applicants")
    public List<RespondedApplicant> getRespondedApplicants(@PathVariable int vacancyId) {
        return vacancyService.getRespondedApplicantsByVacancyId(vacancyId);
    }

}
