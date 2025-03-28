package kg.attractor.movie_review.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Message {
    private Integer id;
    private Integer responded_applicants;
    private String content;
    private LocalDateTime timestamp;
}
