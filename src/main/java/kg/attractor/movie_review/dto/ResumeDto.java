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
    @NotNull
    private boolean isActive;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime createdDate;
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME)
    private LocalDateTime updatedTime;
    @Builder.Default
    private List<EducationDto> education = new ArrayList<>();
    @Builder.Default
    private List<WorkExperienceDto> workExperience = new ArrayList<>();

}