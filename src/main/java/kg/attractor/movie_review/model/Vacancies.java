package kg.attractor.movie_review.model;


import lombok.Data;

import java.security.Timestamp;

@Data
public class Vacancies {
    private int id;
    private String name;
    private String description;
    private int category_id;
    private int salary;
    private int exp_from;
    private int exp_to;
    private boolean is_active;
    private int author_id;
    private Timestamp created_date;
    private Timestamp updated_time;
}
