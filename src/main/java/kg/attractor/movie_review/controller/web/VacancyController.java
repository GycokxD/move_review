package kg.attractor.movie_review.controller.web;


import jakarta.validation.Valid;
import kg.attractor.movie_review.dto.ResumeDto;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.dto.VacancyDto;
import kg.attractor.movie_review.service.CategoryService;
import kg.attractor.movie_review.service.UserService;
import kg.attractor.movie_review.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;
import java.util.Objects;

@Controller
@RequestMapping("/web/vacancies")
@RequiredArgsConstructor
public class VacancyController {
    private final VacancyService vacancyService;
    private final UserService userService;
    private final CategoryService categoryService;

    @GetMapping
    public String listVacancies(
            @RequestParam(required = false, defaultValue = "1") Integer page,
            @RequestParam(required = false, defaultValue = "date") String sort,
            @RequestParam(required = false) Integer categoryId,
            @RequestParam(required = false) Integer salary,
            @RequestParam(required = false) Integer expFrom,
            @RequestParam(required = false) Integer expTo,
            Model model,
            Authentication authentication) {

        int pageSize = 10;
        page = vacancyService.checkPage(page, pageSize);

        List<VacancyDto> vacancies = vacancyService.filterVacancies(page, pageSize, sort, categoryId, salary, expFrom, expTo);

        model.addAttribute("vacancies", vacancies);
        String userType = authentication != null
                ? userService.determineUserType(userService.getUserByEmail(authentication.getName()).getId())
                : "GUEST";
        model.addAttribute("userType", userType);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", vacancyService.countTotalPages(pageSize));
        model.addAttribute("sort", sort);
        model.addAttribute("categoryId", categoryId);
        model.addAttribute("salary", salary);
        model.addAttribute("expFrom", expFrom);
        model.addAttribute("expTo", expTo);
        model.addAttribute("categories", categoryService.getAllCategories());

        return "vacancy/list";
    }


    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("vacancyDto", new VacancyDto());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "vacancy/create";
    }

    @PostMapping("/create")
    public String createVacancy(
            @Valid @ModelAttribute("vacancyDto") VacancyDto vacancyDto,
            BindingResult bindingResult,
            Authentication authentication,
            Model model,
            RedirectAttributes redirectAttributes) {

        model.addAttribute("categories", categoryService.getAllCategories());

        if (bindingResult.hasErrors()) {
            model.addAttribute("errors", bindingResult.getAllErrors());
            return "vacancy/create";
        }

        try {
            UserDto user = userService.getUserByEmail(authentication.getName());
            vacancyDto.setAuthorId(user.getId());
            vacancyService.createVacancy(vacancyDto);
            redirectAttributes.addFlashAttribute("success", "Вакансия успешно создана!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/web/vacancies";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable int id, Model model) {
        VacancyDto vacancy = vacancyService.getVacancyById(id);
        model.addAttribute("vacancy", vacancy);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "vacancy/edit";
    }

    @PostMapping("/{id}/edit")
    public String updateVacancy(
            @PathVariable int id,
            @Valid @ModelAttribute("vacancy") VacancyDto vacancyDto,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Authentication authentication) {

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", bindingResult.getAllErrors());
            return "redirect:/web/vacancies/" + id + "/edit";
        }

        UserDto currentUser = userService.getUserByEmail(authentication.getName());
        VacancyDto existingVacancy = vacancyService.getVacancyById(id);

        if (!Objects.equals(existingVacancy.getAuthorId(), currentUser.getId())) {
            redirectAttributes.addFlashAttribute("error", "Нет прав на редактирование");
            return "redirect:/web/vacancies";
        }

        try {
            UserDto user = userService.getUserByEmail(authentication.getName());
            vacancyDto.setAuthorId(user.getId());

            if (vacancyDto.getExpFrom() > vacancyDto.getExpTo()) {
                throw new IllegalArgumentException("Опыт 'от' не может быть больше опыта 'до'");
            }

            vacancyService.updateVacancy(id, vacancyDto);
            redirectAttributes.addFlashAttribute("success", "Вакансия успешно обновлена!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/web/vacancies";
    }
}