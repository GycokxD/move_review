package kg.attractor.movie_review.model;

import lombok.Data;

import java.time.LocalDateTime;

@Data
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
