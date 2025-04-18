package kg.attractor.movie_review.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "resumes")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Resume {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name= "APPLICANT_ID")
    private User applicant;

    private String name;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name= "CATEGORY_ID")
    private Category category;
    private Integer salary;
    private boolean isActive;
    @Column(name = "created_date")
    private LocalDateTime createdDate;
    @Column(name = "update_time")
    private LocalDateTime updatedTime;

    @OneToMany(mappedBy = "resume")
    private List<EducationInfo> educationInfos;

    @OneToMany(mappedBy = "resume")
    private List<WorkExperienceInfo> workExperience;

    @OneToMany(mappedBy = "resume")
    private List<ContactInfo> contactInfos;
}
