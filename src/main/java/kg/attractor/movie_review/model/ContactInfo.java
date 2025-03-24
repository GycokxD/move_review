package kg.attractor.movie_review.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ContactInfo {
    private int id;
    private int typeId;
    private int resumeId;
    private String value;
}
