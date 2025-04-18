package kg.attractor.movie_review.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class VacancyDto {
    private Integer id;

    @NotBlank(message = "Название обязательно")
    private String name;

    @NotBlank(message = "Описание обязательно")
    private String description;

    @NotNull(message = "Категория обязательна")
    @Positive(message = "Неверный ID категории")
    private Integer categoryId;

    @NotNull(message = "Зарплата обязательна")
    @PositiveOrZero(message = "Зарплата не может быть отрицательной")
    private Integer salary;

    @NotNull(message = "Опыт от обязателен")
    @PositiveOrZero(message = "Опыт должен быть положительным")
    private Integer expFrom;

    @NotNull(message = "Опыт до обязателен")
    @PositiveOrZero(message = "Опыт должен быть положительным")
    private Integer expTo;

    @NotNull(message = "Статус активности обязателен")
    private Boolean isActive;

    @NotNull(message = "Автор обязателен")
    @Positive(message = "Неверный ID автора")
    private Integer authorId;

    private LocalDateTime createdDate;
    private LocalDateTime updatedTime;
}