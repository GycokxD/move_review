package kg.attractor.movie_review.controller.web;


import jakarta.validation.Valid;
import kg.attractor.movie_review.dto.ResumeDto;
import kg.attractor.movie_review.dto.ResumeRequest;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.service.CategoryService;
import kg.attractor.movie_review.service.ResumeService;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Objects;

@Controller
@RequestMapping("/web/resumes")
@RequiredArgsConstructor
public class ResumeController {
    private final ResumeService resumeService;
    private final UserService userService;
    private final CategoryService categoryService;

    @GetMapping
    public String listResumes(
            @RequestParam(required = false, defaultValue = "1") Integer page,
            Model model,
            Authentication authentication) {

        int pageSize = 10;
        page = resumeService.checkPage(page, pageSize);

        model.addAttribute("resumes", resumeService.getResumes(page, pageSize));
        model.addAttribute("userType",
                userService.determineUserType(userService.getUserByEmail(authentication.getName()).getId()));
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", resumeService.countTotalPages(pageSize));

        return "resume/list";
    }

    @GetMapping("/create")
    public String showCreateForm(Model model) {
        model.addAttribute("resumeRequest", new ResumeRequest());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "resume/create";
    }

    @PostMapping("/create")
    public String createResume(
            @Valid @ModelAttribute("resumeRequest") ResumeRequest request,
            BindingResult bindingResult,
            Authentication authentication,
            Model model,
            RedirectAttributes redirectAttributes) {
        model.addAttribute("categories", categoryService.getAllCategories());

        if (request.getWorkExperience() == null || request.getWorkExperience().isEmpty()) {
            bindingResult.rejectValue("workExperience", "empty.workExperience", "Добавьте хотя бы один опыт работы");
        } else {
            for (int i = 0; i < request.getWorkExperience().size(); i++) {
                var exp = request.getWorkExperience().get(i);
                if (exp.getCompanyName() == null || exp.getCompanyName().isBlank()) {
                    bindingResult.rejectValue("workExperience[" + i + "].companyName", "empty.companyName", "Название компании обязательно");
                }
                if (exp.getPosition() == null || exp.getPosition().isBlank()) {
                    bindingResult.rejectValue("workExperience[" + i + "].position", "empty.position", "Должность обязательна");
                }
                if (exp.getYears() == null || exp.getYears() < 0) {
                    bindingResult.rejectValue("workExperience[" + i + "].years", "invalid.years", "Годы опыта должны быть положительными");
                }
            }
        }

        if (request.getEducation() == null || request.getEducation().isEmpty()) {
            bindingResult.rejectValue("education", "empty.education", "Добавьте хотя бы одно образование");
        } else {
            for (int i = 0; i < request.getEducation().size(); i++) {
                var edu = request.getEducation().get(i);
                if (edu.getInstitution() == null || edu.getInstitution().isBlank()) {
                    bindingResult.rejectValue("education[" + i + "].institution", "empty.institution", "Учебное заведение обязательно");
                }
            }
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("errors", bindingResult.getAllErrors());
            return "resume/create";
        }

        try {
            UserDto user = userService.getUserByEmail(authentication.getName());
            resumeService.createResume(request, user.getId());
            redirectAttributes.addFlashAttribute("success", "Резюме успешно создано!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/web/user/profile";
    }

    @GetMapping("/{id}/edit")
    public String showEditForm(@PathVariable int id, Model model) {
        ResumeDto resume = resumeService.getResumeById(id);
        model.addAttribute("resume", resume);
        model.addAttribute("categories", categoryService.getAllCategories());
        return "resume/edit";
    }

    @PostMapping("/{id}/edit")
    public String updateResume(
            @PathVariable int id,
            @Valid @ModelAttribute("resume") ResumeRequest request,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Authentication authentication) {

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", bindingResult.getAllErrors());
            return "redirect:/web/resumes/" + id + "/edit";
        }

        UserDto currentUser = userService.getUserByEmail(authentication.getName());
        ResumeDto existingResume = resumeService.getResumeById(id);

        if (!Objects.equals(existingResume.getApplicantId(), currentUser.getId())) {
            redirectAttributes.addFlashAttribute("error", "Нет прав на редактирование");
            return "redirect:/web/resumes";
        }

        if (request.getWorkExperience() == null || request.getWorkExperience().isEmpty()) {
            bindingResult.rejectValue("workExperience", "empty.workExperience", "Добавьте опыт работы");
        }

        if (bindingResult.hasErrors()) {
            redirectAttributes.addFlashAttribute("errors", bindingResult.getAllErrors());
            return "redirect:/web/resumes/" + id + "/edit";
        }

        try {
            UserDto user = userService.getUserByEmail(authentication.getName());


            request.setEducation(existingResume.getEducation());
            request.setWorkExperience(existingResume.getWorkExperience());

            resumeService.updateResume(id, request, user.getId());
            redirectAttributes.addFlashAttribute("success", "Резюме успешно обновлено!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/web/resumes";
    }
}
