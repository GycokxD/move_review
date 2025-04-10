package kg.attractor.movie_review.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkExperienceInfo {
    private Integer id;
    private Integer resumeId;

    @Min(value = 0, message = "Опыт работы должен быть положительным числом")
    @Max(value = 50, message = "Опыт работы не может превышать 50 лет")
    @NotNull(message = "Опыт работы обязателен для заполнения")
    private Integer years;

    @NotBlank(message = "Название компании обязательно")
    private String companyName;

    @NotBlank(message = "Должность обязательна для заполнения")
    private String position;

    private String responsibilities;
}
