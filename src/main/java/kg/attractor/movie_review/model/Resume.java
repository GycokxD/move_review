package kg.attractor.movie_review.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Resume {
    private Integer id;
    private Integer applicantId;
    private String name;
    private Integer categoryId;
    private Integer salary;
    private boolean isActive;
    private LocalDateTime createdDate;
    private LocalDateTime updatedTime;
}
