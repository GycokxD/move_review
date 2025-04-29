package kg.attractor.movie_review.service;

import jakarta.mail.MessagingException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.transaction.Transactional;
import kg.attractor.movie_review.dto.RegistrationDto;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.User;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import java.io.UnsupportedEncodingException;
import java.util.List;

public interface UserService{

    void register(RegistrationDto registrationDto);

    UserDto getUserByEmail(String email);

    List<UserDto> getUsers();

    UserDto getUserById(int id);

    List<UserDto> getUsersByName(String name);

    UserDto getUserByPhoneNumber(String phoneNumber);

    void updateUser(int userId, UserDto userDto);

    boolean haveUserInSystem(String email);

    String determineUserType(int userId);

    User getUserEntityById(int userId);

    @Transactional()
    User getUserEntityByEmail(String email);

    User getByResetPasswordToken(String token);

    void updatePassword(User user, String newPassword);

    void makeResetPasswdLink(HttpServletRequest request) throws UsernameNotFoundException, MessagingException, UnsupportedEncodingException;
}
