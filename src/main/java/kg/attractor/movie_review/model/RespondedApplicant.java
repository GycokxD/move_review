package kg.attractor.movie_review.model;

import lombok.Data;

@Data
public class RespondedApplicant {
    private int id;
    private int resumeId;
    private int vacancyId;
    private boolean confirmation;
}
