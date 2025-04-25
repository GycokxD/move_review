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

    @NotBlank(message = "Имя обязательно")
    private String name;

    @NotBlank(message = "Фамилия обязательна")
    private String surname;

    @NotNull(message = "Возраст обязателен")
    @Positive(message = "Возраст должен быть положительным")
    @Max(value = 100, message = "Возраст не может превышать 100 лет")
    private Integer age;

    @NotBlank(message = "Email обязателен")
    @Email(message = "Email должен быть корректным")
    private String email;

    @NotBlank
    @Size(min = 4, max = 24, message = "Length must be >= 4 and <= 24")
    @Pattern(regexp = "^(?=.*\\d)(?=.*[a-z])(?=.*[A-Z])(?=.*[a-zA-Z]).+$", message = "Should contain at least one uppercase letter, one number")
    private String password;

    @NotBlank(message = "Номер телефона обязателен")
    private String phoneNumber;

    private MultipartFile avatarFile;

    private String avatar = "";

    @NotNull
    private boolean enabled;

    @NotNull
    @NotEmpty
    private Set<Integer> roleId;
}