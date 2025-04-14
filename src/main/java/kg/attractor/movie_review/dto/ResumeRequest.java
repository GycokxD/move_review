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
    @NotBlank
    @Size(max = 100)
    private String name;

    @NotNull
    @PositiveOrZero
    private Integer categoryId;

    @NotNull
    @PositiveOrZero
    private Integer salary;

    @NotNull
    private Boolean active;

    @Valid
    @NotEmpty
    private List<EducationInfo> education;

    @Valid
    @NotEmpty
    private List<WorkExperienceInfo> workExperience;
}