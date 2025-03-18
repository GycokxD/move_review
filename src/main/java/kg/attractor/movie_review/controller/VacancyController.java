package kg.attractor.movie_review.controller;

import kg.attractor.movie_review.model.Vacancy;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("vacancies")
public class VacancyController {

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

    @GetMapping
    public HttpStatus getVacancies() {
        //TODO доработать реализацию возврата всех вакансий
        return HttpStatus.OK;
    }

    @GetMapping("{vacancyId}/applicants")
    public HttpStatus getApplicants(@PathVariable("vacancyId") String vacancyID) {
        //TODO по айди вакансии доставать откликнувшихся соискателей
        return HttpStatus.OK;
    }

    @GetMapping("active")
    public HttpStatus getActiveVacancies() {
        //TODO showing all vacancies
        return HttpStatus.OK;
    }

}
