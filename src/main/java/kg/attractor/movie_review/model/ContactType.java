package kg.attractor.movie_review.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Entity
@Table(name = "contact_types")
@Getter
@Setter
public class ContactType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer type;

    @OneToMany(mappedBy = "type", fetch = FetchType.LAZY)
    private List<ContactInfo> contactInfos;
}
