package kg.attractor.movie_review.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RespondedApplicantDto {
    private int id;
    @NotNull
    private int resumeId;
    @NotNull
    private int vacancyId;
    @NotBlank
    private boolean confirmation;
}