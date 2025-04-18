package kg.attractor.movie_review.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class WorkExperienceDto {
    private Integer id;
    @NotNull
    @Positive
    private Integer resumeId;
    @NotNull
    @Positive
    private Integer years;
    @NotBlank
    private String companyName;
    @NotBlank
    private String position;
    @NotBlank
    private String responsibilities;
}
