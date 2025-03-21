package kg.attractor.movie_review.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Message {
    private int id;
    private int responded_applicants;
    private String content;
    private LocalDateTime timestamp;
}
