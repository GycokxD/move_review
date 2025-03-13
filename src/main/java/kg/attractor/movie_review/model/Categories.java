package kg.attractor.movie_review.model;

import lombok.Data;

@Data
public class Categories {
    private int id;
    private String name;
    private int parent_id;
}
