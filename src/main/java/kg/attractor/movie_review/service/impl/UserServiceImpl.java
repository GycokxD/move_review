package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.dao.UserDao;
import kg.attractor.movie_review.dao.VacancyDao;
import kg.attractor.movie_review.dto.UserDto;
import kg.attractor.movie_review.exceptions.EmailAlreadyExistsException;
import kg.attractor.movie_review.exceptions.UserNotFoundException;
import kg.attractor.movie_review.model.RespondedApplicant;
import kg.attractor.movie_review.model.User;
import kg.attractor.movie_review.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private List<User> userList = new ArrayList<>();
    private final UserDao userDao;
    private final VacancyDao vacancyDao;


    @Override
    public void register(String email, String password, String accountType) {
        //TODO реализовать логику регистрации
    }
    @Override
    public void login(String email, String password) {
        //TODO реализовать логику входа в систему
    }


    @Override
    public UserDto getUserByEmail(String email) {
        User user = userDao.getUserByEmail(email)
                .orElseThrow(UserNotFoundException::new);
        return convertToDto(user);
    }

    @Override
    public List<UserDto> getUsersByName(String name) {
        List<User> users = userDao.getUsersByName(name);
        return users.stream()
                .map(e -> UserDto.builder()
                        .id(e.getId())
                        .name(e.getName())
                        .surname(e.getSurname())
                        .age(e.getAge())
                        .email(e.getEmail())
                        .password(e.getPassword())
                        .phoneNumber(e.getPhoneNumber())
                        .avatar(e.getAvatar())
                        .accountType(e.getAccountType())
                        .build())
                .toList();
    }

    @Override
    public UserDto getUserByPhoneNumber(String phoneNumber) {
        User user = userDao.getUserByPhoneNumber(phoneNumber)
                .orElseThrow(UserNotFoundException::new);
        return convertToDto(user);
    }

    @Override
    public List<UserDto> getUsers() {
        List<User> list = userDao.getUsers();
        return list.stream()
                .map(e -> UserDto.builder()
                        .id(e.getId())
                        .name(e.getName())
                        .surname(e.getSurname())
                        .age(e.getAge())
                        .email(e.getEmail())
                        .password(e.getPassword())
                        .phoneNumber(e.getPhoneNumber())
                        .avatar(e.getAvatar())
                        .accountType(e.getAccountType())
                        .build())
                .toList();
    }

    @Override
    public UserDto getUserById(int id) {
        User user = userDao.getUserById(id)
                .orElseThrow(UserNotFoundException::new);
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .age(user.getAge())
                .email(user.getEmail())
                .password(user.getPassword())
                .phoneNumber(user.getPhoneNumber())
                .avatar(user.getAvatar())
                .accountType(user.getAccountType())
                .build();
    }

    @Override
    public void addUser(UserDto userDto) {
        User user = new User();
        user.setId(userDto.getId());
        user.setName(userDto.getName());
        user.setPassword(userDto.getPassword());

        userDao.create(user);
    }

    @Override
    public int createUserAndReturnId(UserDto userDto) {
        User user = new User();
        user.setId(userDto.getId());
        user.setName(userDto.getName());
        user.setPassword(userDto.getPassword());

        return userDao.createAndReturnId(user);
    }

    private UserDto convertToDto(User user) {
        return UserDto.builder()
                .id(user.getId())
                .name(user.getName())
                .surname(user.getSurname())
                .age(user.getAge())
                .email(user.getEmail())
                .phoneNumber(user.getPhoneNumber())
                .avatar(user.getAvatar())
                .accountType(user.getAccountType())
                .build();
    }

    @Override
    public List<RespondedApplicant> getRespondedApplicantsByVacancyId(int vacancyId) {
        return vacancyDao.getRespondedApplicantsByVacancyId(vacancyId);
    }

    @Override
    public void updateUser(int userId, UserDto userDto) {
        User existingUser = userDao.getUserById(userId)
                .orElseThrow(UserNotFoundException::new);

        if (!existingUser.getEmail().equals(userDto.getEmail()) &&
                userDao.haveUserInSystem(userDto.getEmail())) {
            throw new EmailAlreadyExistsException();
        }

        User userToUpdate = new User();
        userToUpdate.setId(userId);
        userToUpdate.setName(userDto.getName());
        userToUpdate.setSurname(userDto.getSurname());
        userToUpdate.setAge(userDto.getAge());
        userToUpdate.setEmail(userDto.getEmail());
        userToUpdate.setPhoneNumber(userDto.getPhoneNumber());
        userToUpdate.setAvatar(userDto.getAvatar());
        userToUpdate.setAccountType(existingUser.getAccountType());

        userDao.updateUser(userToUpdate);
    }
}
