package kg.attractor.movie_review.repositories;

import kg.attractor.movie_review.model.Authority;
import kg.attractor.movie_review.model.Role;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface RoleRepository extends JpaRepository<Role, Integer> {
    Optional<Role> findByAuthority(Authority authority);
}
