package kg.attractor.movie_review.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
    private Integer resumeId;
    @NotNull
    private Integer years;
    @NotBlank
    private String companyName;
    @NotBlank
    private String position;
    private String responsibilities;
}
