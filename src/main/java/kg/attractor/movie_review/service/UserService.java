package kg.attractor.movie_review.service;

import kg.attractor.movie_review.dto.RegistrationDto;
import kg.attractor.movie_review.dto.RespondedApplicantDto;
import kg.attractor.movie_review.dto.UserDto;
import org.springframework.security.core.userdetails.UserDetailsService;

import java.util.List;

public interface UserService extends UserDetailsService {

    void register(RegistrationDto registrationDto, String accountType);

    void register(RegistrationDto registrationDto);

    void login(String email, String password);

    UserDto getUserByEmail(String email);

    List<UserDto> getUsers();

    int createUserAndReturnId(UserDto userDto);

    void addUser(UserDto userDto);

    UserDto getUserById(int id);

    List<UserDto> getUsersByName(String name);

    UserDto getUserByPhoneNumber(String phoneNumber);

    List<RespondedApplicantDto> getRespondedApplicantsByVacancyId(int vacancyId);

    void updateUser(int userId, UserDto userDto);

    String determineUserType(int userId);

    boolean haveUserInSystem(String email);
}
