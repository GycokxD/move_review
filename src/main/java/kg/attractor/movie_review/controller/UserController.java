package kg.attractor.movie_review.controller;

import kg.attractor.movie_review.model.User;
import kg.attractor.movie_review.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("users")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("register")
    public HttpStatus register(String email, String password, String accountType) {
        //TODO registration
        userService.register(email, password, accountType);
        return HttpStatus.CREATED;
    }

    @PostMapping("login")
    public HttpStatus login(String email, String password) {
        //TODO authorization
        userService.login(email, password);
        return HttpStatus.OK;
    }

    @GetMapping()
    public List<User> getUsers() {
        //TODO Users DTO
        return userService.getUserList();
    }

    @GetMapping("{email}")
    public User getUserByEmail(@PathVariable("email") String email) {
        //TODO searching by mail
        return userService.getUserByEmail(email);
    }

}
