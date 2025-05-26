package kg.attractor.movie_review.repositories;

import kg.attractor.movie_review.model.Category;
import kg.attractor.movie_review.model.User;
import kg.attractor.movie_review.model.Vacancy;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VacancyRepository extends JpaRepository<Vacancy, Integer> {
    List<Vacancy> findAllByCategory(Category category);

    List<Vacancy> findAllByAuthor(User author);

    @Query(value = "SELECT * FROM vacancies WHERE is_active = ?", nativeQuery = true)
    List<Vacancy> findAllByIsActive(boolean isActive);

    @Query("SELECT DISTINCT v FROM Vacancy v " +
            "JOIN v.respondedApplicants ra " +
            "JOIN ra.resume r " +
            "JOIN r.applicant a " +
            "WHERE a.id = :userId")
    List<Vacancy> findVacanciesByRespondedUser(@Param("userId") int userId);

    @Query("SELECT v FROM Vacancy v WHERE " +
            "(:categoryId IS NULL OR v.category.id = :categoryId) AND " +
            "(:salary IS NULL OR v.salary >= :salary) AND " +
            "(:expFrom IS NULL OR v.expFrom >= :expFrom) AND " +
            "(:expTo IS NULL OR v.expTo <= :expTo)")
    List<Vacancy> findByFilters(
            @Param("categoryId") Integer categoryId,
            @Param("salary") Integer salary,
            @Param("expFrom") Integer expFrom,
            @Param("expTo") Integer expTo,
            Pageable pageable);
}
