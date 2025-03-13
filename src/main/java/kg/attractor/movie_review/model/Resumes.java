package kg.attractor.movie_review.model;

import lombok.Data;

import java.security.Timestamp;

@Data
public class Resumes {
    private int id;
    private int applicant_id;
    private String name;
    private int category_id;
    private int salary;
    private boolean is_active;
    private Timestamp created_date;
    private Timestamp updated_time;
}
