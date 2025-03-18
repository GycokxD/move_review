package kg.attractor.movie_review.model;


import lombok.Data;

import java.security.Timestamp;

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
    private Timestamp createdDate;
    private Timestamp updatedTime;
}
