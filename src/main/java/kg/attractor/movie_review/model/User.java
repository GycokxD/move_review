package kg.attractor.movie_review.model;

import jakarta.persistence.*;
import lombok.*;

@Setter
@Getter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name= "USERS")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String name;
    private String surname;
    private Integer age;
    private String email;
    private String password;
    @Column(name= "phone_number")
    private String phoneNumber;
    private String avatar;
    private boolean enabled;

    @ManyToOne
    @JoinColumn(name= "ROLE_ID")
    private Role role;
}
