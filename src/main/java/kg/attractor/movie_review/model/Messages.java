package kg.attractor.movie_review.model;

import lombok.Data;

import java.security.Timestamp;

@Data
public class Messages {
    private int id;
    private int responded_applicants;
    private String content;
    private Timestamp timestamp;
}
