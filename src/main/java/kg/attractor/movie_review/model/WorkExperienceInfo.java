package kg.attractor.movie_review.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class WorkExperienceInfo {
    private int id;
    private int resumeId;
    private int years;
    private String company_name;
    private String position;
    private String responsibilities;
}
