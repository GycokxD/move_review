package kg.attractor.movie_review.controller.web;

import jakarta.validation.Valid;
import kg.attractor.movie_review.dto.RegistrationDto;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.exceptions.UserNotFoundException;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/web/auth")
@RequiredArgsConstructor
@Slf4j
public class AuthController {
    private final UserService userService;

    @GetMapping("/register")
    public String showRegistrationForm(Model model, Authentication authentication) {
        if (authentication != null && authentication.isAuthenticated()) {
            return "redirect:/";
        }
        model.addAttribute("userType");
        model.addAttribute("registrationDto", new RegistrationDto());
        return "auth/register";
    }

    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("registrationDto") RegistrationDto registrationDto,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes) {

        if (bindingResult.hasErrors()) {
            return "auth/register";
        }

        if (userService.haveUserInSystem(registrationDto.getEmail())) {
            bindingResult.rejectValue("email", "error.email", "Email уже занят");
            return "auth/register";
        }

        try {
            userService.register(registrationDto);

            redirectAttributes.addFlashAttribute("success",
                    "Регистрация успешна! Теперь вы можете войти.");
            return "redirect:/web/auth/login";

        } catch (Exception e) {
            redirectAttributes.addFlashAttribute("error",
                    "Ошибка при регистрации: " + e.getMessage());
            return "redirect:/web/auth/register";
        }
    }

    @GetMapping("/login")
    public String showLoginForm(@RequestParam(required = false) String error,
                                Model model,
                                Authentication authentication) {
        String userType = "GUEST";

        if (authentication != null && authentication.isAuthenticated()) {
            try {
                UserDto user = userService.getUserByEmail(authentication.getName());
                userType = userService.determineUserType(user.getId());
            } catch (UserNotFoundException e) {
                log.error("User not found for authentication: {}", authentication.getName());
            }
        }

        model.addAttribute("userType", userType);

        if (error != null) {
            model.addAttribute("error", "Неверный email или пароль");
        }
        return "auth/login";
    }
}