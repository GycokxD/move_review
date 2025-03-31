package kg.attractor.movie_review.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.WorkExperienceInfo;
import lombok.*;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResumeRequest {
    @NotNull
    @Positive
    private Integer applicantId;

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

    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime updatedTime;

    @Valid
    @Builder.Default
    private List<EducationInfo> education = new ArrayList<>();

    @Valid
    @Builder.Default
    private List<WorkExperienceInfo> workExperience = new ArrayList<>();
}