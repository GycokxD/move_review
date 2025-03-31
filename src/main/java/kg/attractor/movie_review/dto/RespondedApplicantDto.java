package kg.attractor.movie_review.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RespondedApplicantDto {
    private Integer id;
    @NotNull
    @Positive
    private Integer resumeId;
    @NotNull
    @Positive
    private Integer vacancyId;
    @NotBlank
    private boolean confirmation;
}