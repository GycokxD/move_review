package kg.attractor.movie_review.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.WorkExperienceInfo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResumeRequest {
    @NotBlank(message = "Название обязательно")
    private String name;

    @NotNull(message = "Категория обязательна")
    private Integer categoryId;

    @NotNull(message = "Зарплата обязательна")
    @PositiveOrZero(message = "Зарплата не может быть отрицательной")
    private Integer salary;

    @NotNull(message = "Статус активности обязателен")
    private boolean active;

    @Valid
    @NotEmpty(message = "Добавьте хотя бы одно место работы")
    private List<WorkExperienceInfo> workExperience;

    @Valid
    @NotEmpty(message = "Добавьте информацию об образовании")
    private List<EducationInfo> education;
}