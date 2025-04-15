package kg.attractor.movie_review.controller.web;

import jakarta.validation.Valid;
import kg.attractor.movie_review.dto.RegistrationDto;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/web/auth")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("registrationDto", new RegistrationDto());
        return "auth/register";
    }

    @PostMapping("/register")
    public String registerUser(
            @Valid @ModelAttribute("registrationDto") RegistrationDto registrationDto,
            BindingResult bindingResult,
            RedirectAttributes redirectAttributes,
            Model model
    ) {
        if (bindingResult.hasErrors()) {
            model.addAttribute("registrationDto", registrationDto);
            return "auth/register";
        }

        if (userService.haveUserInSystem(registrationDto.getEmail())) {
            bindingResult.rejectValue("email", "error.email", "Email уже занят");
            return "auth/register";
        }

        try {
            userService.register(registrationDto);
            redirectAttributes.addFlashAttribute("success", "Регистрация успешна! Теперь войдите.");
            return "redirect:/web/auth/login";
        } catch (Exception e) {
            bindingResult.reject("globalError", "Ошибка регистрации: " + e.getMessage());
            return "auth/register";
        }
    }

    @GetMapping("/login")
    public String showLoginForm(@RequestParam(required = false) String error, Model model) {
        if (error != null) {
            model.addAttribute("error", "Invalid email or password");
        }
        return "auth/login";
    }
}