package kg.attractor.movie_review.controller.web;


import jakarta.validation.Valid;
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

@Controller
@RequestMapping("/web/vacancies")
@RequiredArgsConstructor
public class VacancyController {
    private final VacancyService vacancyService;
    private final UserService userService;
    private final CategoryService categoryService;

    @GetMapping
    public String listVacancies(Model model, Authentication authentication) {
        model.addAttribute("vacancies", vacancyService.getAllVacancies());
        model.addAttribute("userType",
                userService.determineUserType(userService.getUserByEmail(authentication.getName()).getId()));
        return "vacancy/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("vacancyDto", new VacancyDto());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "vacancy/create";
    }

    @PostMapping("/create")
    public String createVacancy(@ModelAttribute @Valid VacancyDto vacancyDto, BindingResult bindingResult, Authentication authentication, Model model) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("categories", categoryService.getAllCategories());
            return "vacancy/create";
        }

        UserDto user = userService.getUserByEmail(authentication.getName());
        vacancyDto.setAuthorId(user.getId());
        vacancyService.createVacancy(vacancyDto);
        return "redirect:/web/vacancies";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable int id, Model model) {
        model.addAttribute("vacancy", vacancyService.getVacancyById(id));
        return "vacancy/edit";
    }

    @PostMapping("/{id}/edit")
    public String updateVacancy(@PathVariable int id, @ModelAttribute VacancyDto vacancyDto) {
        vacancyService.updateVacancy(id, vacancyDto);
        return "redirect:/web/vacancies";
    }
}