package kg.attractor.movie_review.model;

import lombok.Data;

import java.util.Date;

@Data
public class Education_info {
    private int id;
    private int resume_id;
    private String institution;
    private String program;
    private Date start_date;
    private Date end_date;
    private String degree;
}
