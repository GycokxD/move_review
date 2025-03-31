package kg.attractor.movie_review.dto;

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
public class ResumeDto {
    private Integer id;
    @NotNull
    @Positive
    private Integer applicantId;
    @NotBlank
    private String name;
    @NotNull
    @PositiveOrZero
    private Integer categoryId;
    @NotNull
    @PositiveOrZero
    private Integer salary;
    @NotBlank
    private boolean isActive;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    @NotBlank
    private LocalDateTime createdDate;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime updatedTime;
    @Builder.Default
    private List<EducationInfo> education = new ArrayList<>();
    @Builder.Default
    private List<WorkExperienceInfo> workExperience = new ArrayList<>();

}