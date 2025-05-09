package kg.attractor.movie_review.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.NumberFormat;
import org.springframework.web.multipart.MultipartFile;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Integer id;

    @NotBlank(message = "{NotEmpty}")
    private String name;

    @NotBlank(message = "{NotEmpty}")
    private String surname;

    @NotNull(message = "{NotEmpty}")
    @Positive(message = "{Positive.age}")
    @Max(value = 100, message = "{Max.age}")
    private Integer age;

    @NotBlank(message = "{NotEmpty}")
    @Email(message = "{Email}")
    private String email;

    @NotBlank(message = "{NotEmpty}")
    @Size(min = 4, max = 24, message = "{Size.password}")
    @Pattern(regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z]).+$",
            message = "{Pattern.password}")
    private String password;

    @NotBlank(message = "{NotEmpty}")
    private String phoneNumber;

    private MultipartFile avatarFile;

    private String avatar = "";

    @NotNull(message = "{NotEmpty}")
    private boolean enabled;

    @NotNull(message = "{NotEmpty}")
    @NotEmpty(message = "{NotEmpty}")
    private Set<Integer> roleId;
}










