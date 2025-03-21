package kg.attractor.movie_review.service;

import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.model.User;

import java.util.List;

public interface UserService {
    void register(String email, String password, String accountType);

    void login(String email, String password);

    User getUserByEmail(String email);

    List<UserDto> getUsers();

    int createUserAndReturnId(UserDto userDto);

    void addUser(UserDto userDto);

    UserDto getUserById(int id);

    List<UserDto> getUsersByName(String name);

    UserDto getUserByPhoneNumber(String phoneNumber);

    boolean userExists(String email);
}
