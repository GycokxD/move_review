package kg.attractor.movie_review.service;

import jakarta.transaction.Transactional;
import kg.attractor.movie_review.dto.RegistrationDto;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.model.Resume;
import kg.attractor.movie_review.model.User;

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

    @Transactional()
    List<Resume> getUserResumes(String email);
}
