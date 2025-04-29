package kg.attractor.movie_review.repositories;

import kg.attractor.movie_review.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {
    Optional<User> findByEmail(String email);
    Optional<User> findByPhoneNumber(String phoneNumber);
    boolean existsByEmail(String email);
    List<User> findAllByNameContainingIgnoreCase(String name);
    Optional<User> findByResetPasswordToken(String token);
}
