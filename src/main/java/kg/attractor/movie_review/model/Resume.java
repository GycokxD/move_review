package kg.attractor.movie_review.model;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Resume {
    private int id;
    private int applicantId;
    private String name;
    private int categoryId;
    private int salary;
    private boolean isActive;
    private LocalDateTime createdDate;
    private LocalDateTime updatedTime;
}
