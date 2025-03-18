package kg.attractor.movie_review.model;

import lombok.Data;

import java.util.Date;

@Data
public class Education_info {
    private int id;
    private int resumeId;
    private String institution;
    private String program;
    private Date startDate;
    private Date endDate;
    private String degree;
}
