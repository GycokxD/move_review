package kg.attractor.movie_review.controller.web;

import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.service.ApplicationService;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/web/applications")
@RequiredArgsConstructor
public class ApplicationController {
    private final ApplicationService applicationService;
    private final UserService userService;

    @GetMapping("/apply/{vacancyId}")
    public String showApplyForm(@PathVariable int vacancyId,
                                Model model,
                                Authentication authentication) {
        String email = authentication.getName();
        List<Resume> resumes = applicationService.getUserResumes(email);

        model.addAttribute("vacancyId", vacancyId);
        model.addAttribute("resumes", resumes);
        return "applications/apply";
    }

    @PostMapping("/apply")
    public String handleApplication(@RequestParam int vacancyId,
                                    @RequestParam int resumeId,
                                    Authentication authentication,
                                    RedirectAttributes redirectAttributes) {
        try {
            applicationService.applyToVacancy(resumeId, vacancyId, authentication.getName());
            redirectAttributes.addFlashAttribute("success", "Отклик успешно отправлен!");
        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/web/vacancies/" + vacancyId;
    }
}