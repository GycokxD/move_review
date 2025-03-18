package kg.attractor.movie_review.model;

import lombok.Data;

import java.security.Timestamp;

@Data
public class Resume {
    private int id;
    private int applicantId;
    private String name;
    private int categoryId;
    private int salary;
    private boolean isActive;
    private Timestamp createdDate;
    private Timestamp updatedTime;
}
