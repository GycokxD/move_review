package kg.attractor.movie_review.model;


import lombok.Data;

import java.time.LocalDateTime;

@Data
public class Vacancy {
    private int id;
    private String name;
    private String description;
    private int categoryId;
    private int salary;
    private int expFrom;
    private int expTo;
    private boolean isActive;
    private int authorId;
    private LocalDateTime createdDate;
    private LocalDateTime updatedTime;
}
