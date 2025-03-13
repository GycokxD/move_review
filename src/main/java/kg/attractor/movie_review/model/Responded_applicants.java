package kg.attractor.movie_review.model;

import lombok.Data;

@Data
public class Responded_applicants {
    private int id;
    private int resume_id;
    private int vacancy_id;
    private boolean confirmation;
}
