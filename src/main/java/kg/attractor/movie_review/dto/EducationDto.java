package kg.attractor.movie_review.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDateTime;
import java.util.Date;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EducationDto {
    private Integer id;
    @NotNull
    @Positive
    private Integer resumeId;
    @NotBlank
    private String institution;
    @NotBlank
    private String program;
    @DateTimeFormat
    private LocalDateTime startDate;
    @DateTimeFormat
    private LocalDateTime endDate;
    @NotBlank
    private String degree;
}
