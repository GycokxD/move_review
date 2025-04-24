package kg.attractor.movie_review.controller.web;

import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
@RequiredArgsConstructor
public class MainController {
    private final UserService userService;

    @GetMapping("/")
    public String home(Model model, Authentication authentication) {
        String userType = "GUEST";

        if (authentication != null && authentication.isAuthenticated()) {
            UserDto user = userService.getUserByEmail(authentication.getName());
            userType = userService.determineUserType(user.getId());
        }

        model.addAttribute("userType", userType);
        return "home";
    }
}
