package kg.attractor.movie_review.service;

import kg.attractor.movie_review.model.User;

import java.util.List;

public interface UserService {
    void register(String email, String password, String accountType);

    void login(String email, String password);

    User getUserByEmail(String email);

    List<User> getUserList();
}
