package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.model.User;
import kg.attractor.movie_review.service.UserService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private List<User> userList = new ArrayList<>(); //TODO необходимо доработать импорт пользователей из БД или т.п


    @Override
    public void register(String email, String password, String accountType) {
        //TODO реализовать логику регистрации
        userList.add(User.builder()
                        .email(email)
                        .password(password)
                        .accountType(accountType)
                .build());
    }
    @Override
    public void login(String email, String password) {
        //TODO реализовать логику входа в систему
    }


    //TODO доработать методы ниже когда будет доработан импорт пользователей из БД
    @Override
    public User getUserByEmail(String email) {

        return null;
//        return userList.stream()
//                .filter(e -> e.getEmail() == email)
//                .findFirst()
//                .orElseThrow();
    }
    @Override
    public List<User> getUserList() {
        return List.of();
    }

}
