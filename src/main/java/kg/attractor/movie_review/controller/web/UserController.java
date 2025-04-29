package kg.attractor.movie_review.controller.web;


import jakarta.validation.Valid;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.exceptions.UserNotFoundException;
import kg.attractor.movie_review.service.ResumeService;
import kg.attractor.movie_review.service.UserService;
import kg.attractor.movie_review.service.VacancyService;
import kg.attractor.movie_review.util.FileUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.security.Principal;

@Controller
@RequestMapping("/web/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final ResumeService resumeService;
    private final VacancyService vacancyService;
    private final FileUtil fileUtil;

    @GetMapping("/profile")
    public String profile(Model model, Principal principal) {
        if (principal == null) {
            return "redirect:/web/auth/login";
        }

        UserDto user = userService.getUserByEmail(principal.getName());
        model.addAttribute("user", user);

        String userType = userService.determineUserType(user.getId());
        model.addAttribute("userType", userService.determineUserType(user.getId()));

        if ("APPLICANT".equals(userType)) {
            model.addAttribute("resumes", resumeService.getResumesByUserId(user.getId()));
        } else {
            model.addAttribute("vacancies", vacancyService.getVacanciesByAuthor(user.getId()));
        }

        return "user/profile";
    }

    @GetMapping("/edit")
    public String editProfile(Model model, Principal principal, RedirectAttributes redirectAttributes) {
        if (principal == null) {
            redirectAttributes.addFlashAttribute("error", "Требуется авторизация");
            return "redirect:/web/auth/login";
        }

        try {
            UserDto user = userService.getUserByEmail(principal.getName());
            model.addAttribute("user", user);
            return "user/edit";
        } catch (UserNotFoundException e) {
            redirectAttributes.addFlashAttribute("error", "Пользователь не найден");
            return "redirect:/web/auth/login";
        }
    }

    @PostMapping("/edit")
    public String updateProfile(
            @Valid @ModelAttribute("user") UserDto userDto,
            BindingResult bindingResult,
            Model model,
            Principal principal,
            RedirectAttributes redirectAttributes) {

        if (principal == null) {
            redirectAttributes.addFlashAttribute("error", "Требуется авторизация");
            return "redirect:/web/auth/login";
        }

        try {
            UserDto currentUser = userService.getUserByEmail(principal.getName());

            if (bindingResult.hasErrors()) {
                model.addAttribute("user", currentUser);
                return "user/edit";
            }

            if (userDto.getAvatarFile() != null && !userDto.getAvatarFile().isEmpty()) {
                if (currentUser.getAvatar() != null) {
                    fileUtil.deleteAvatar(currentUser.getAvatar());
                }
                String newAvatar = fileUtil.saveAvatar(userDto.getAvatarFile());
                userDto.setAvatar(newAvatar);
            } else {
                userDto.setAvatar(currentUser.getAvatar());
            }

            userService.updateUser(currentUser.getId(), userDto);
            redirectAttributes.addFlashAttribute("success", "Профиль успешно обновлен");

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error", "Ошибка при обновлении профиля: " + e.getMessage());
        }

        return "redirect:/web/user/edit";
    }
}