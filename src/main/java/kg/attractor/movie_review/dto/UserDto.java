package kg.attractor.movie_review.dto;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.format.annotation.NumberFormat;
import org.springframework.web.multipart.MultipartFile;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
    private Integer id;
    @NotBlank
    private String name;
    @NotBlank
    private String surname;
    @NotNull
    @Positive
    @Max(100)
    private Integer age;
    @NotBlank
    @Email
    private String email;
    @NotBlank
    @Size(min = 4, max = 24, message = "Length must be >= 4 and <= 24")
    @Pattern(regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[a-zA-Z]).+$", message = "Should contain at least one uppercase letter, one number")
    private String password;
    @NotBlank
    @NumberFormat
    private String phoneNumber;

    @NotNull
    private MultipartFile avatarFile;

    private String avatar;

    @NotNull
    private boolean enabled;

    @NotNull
    private Integer roleId;
}