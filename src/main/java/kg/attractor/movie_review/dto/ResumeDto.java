package kg.attractor.movie_review.dto;

import kg.attractor.movie_review.model.EducationInfo;
import kg.attractor.movie_review.model.WorkExperienceInfo;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ResumeDto {
    private int id;
    private int applicantId;
    private String name;
    private int categoryId;
    private int salary;
    private boolean isActive;
    private LocalDateTime createdDate;
    private LocalDateTime updatedTime;
    private List<EducationInfo> education;
    private List<WorkExperienceInfo> workExperience;
}