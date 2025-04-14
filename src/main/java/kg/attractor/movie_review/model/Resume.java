package kg.attractor.movie_review.model;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Resume {
    private Integer id;
    private Integer applicantId;
    private String name;
    private Integer categoryId;
    private Integer salary;
    private boolean isActive;
    private LocalDateTime createdDate;
    private LocalDateTime updatedTime;
}
