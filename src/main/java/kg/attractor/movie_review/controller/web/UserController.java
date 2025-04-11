package kg.attractor.movie_review.controller.web;


import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.service.ResumeService;
import kg.attractor.movie_review.service.UserService;
import kg.attractor.movie_review.service.VacancyService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.security.Principal;

@Controller
@RequestMapping("/web/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final ResumeService resumeService;
    private final VacancyService vacancyService;

    @GetMapping("/profile")
    public String profile(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/web/auth/login";
        }

        UserDto user = userService.getUserByEmail(principal.getName());
        model.addAttribute("user", user);

        String userType = userService.determineUserType(user.getId());
        model.addAttribute("userType", userType);

        if ("APPLICANT".equals(userType)) {
            model.addAttribute("resumes", resumeService.getResumesByUserId(user.getId()));
        } else {
            model.addAttribute("vacancies", vacancyService.getVacanciesByAuthor(user.getId()));
        }

        return "user/profile";
    }

        @GetMapping("/edit")
    public String editProfile(Model model) {
        model.addAttribute("user", userService.getUserById(1));
        return "user/edit";
    }
}