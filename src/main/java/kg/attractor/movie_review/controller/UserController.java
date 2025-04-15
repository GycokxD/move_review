package kg.attractor.movie_review.controller;

import jakarta.validation.Valid;
import kg.attractor.movie_review.dto.RegistrationDto;
import kg.attractor.movie_review.dto.RespondedApplicantDto;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController("restUser")
@RequestMapping("api/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@Valid @RequestBody RegistrationDto registrationDto) {
        if (userService.haveUserInSystem(registrationDto.getEmail())) {
            return ResponseEntity
                    .badRequest()
                    .body("Error: Email is already in use!");
        }

        UserDto userDto = new UserDto();
        userDto.setName(registrationDto.getName());
        userDto.setSurname(registrationDto.getSurname());
        userDto.setAge(registrationDto.getAge());
        userDto.setEmail(registrationDto.getEmail());
        userDto.setPassword(registrationDto.getPassword());
        userDto.setPhoneNumber(registrationDto.getPhoneNumber());

        userService.register(registrationDto, registrationDto.getAccountType());

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body("User registered successfully!");
    }

    @PostMapping("login")
    public HttpStatus login(String email, String password) {
        //TODO authorization
        userService.login(email, password);
        return HttpStatus.OK;
    }

    @GetMapping
    public List<UserDto> getUsers() {
        return userService.getUsers();
    }

    @GetMapping("{id}")
    public UserDto getUserById(@PathVariable Integer id) {
        return userService.getUserById(id);
    }

    @PostMapping("add")
    public HttpStatus createUser(@RequestBody @Valid UserDto userDto) {
        userService.addUser(userDto);
        return HttpStatus.OK;
    }

    @PostMapping("withId")
    public int createAndReturnId(@RequestBody @Valid UserDto userDto) {
        return userService.createUserAndReturnId(userDto);
    }


    @GetMapping("by-email/{email}")
    public UserDto getUserByEmail(@PathVariable String email) {
        return userService.getUserByEmail(email);
    }

    @GetMapping("by-phone/{phoneNumber}")
    public UserDto getUserByPhoneNumber(@PathVariable String phoneNumber) {
        return userService.getUserByPhoneNumber(phoneNumber);
    }

    @GetMapping("by-name")
    public List<UserDto> getUsersByName(@RequestParam String name) {
        return userService.getUsersByName(name);
    }

    @GetMapping("{vacancyId}/applicants")
    public List<RespondedApplicantDto> getRespondedApplicants(@PathVariable Integer vacancyId) {
        return userService.getRespondedApplicantsByVacancyId(vacancyId);
    }

    @PutMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void updateUser (
            @PathVariable Integer id,
            @RequestBody @Valid UserDto userDto) {
        userService.updateUser (id, userDto);
    }
}
