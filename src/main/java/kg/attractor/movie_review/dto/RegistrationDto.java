package kg.attractor.movie_review.dto;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegistrationDto {
    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Surname is required")
    private String surname;

    @NotNull(message = "Age is required")
    @Min(value = 18, message = "Age must be at least 18")
    private Integer age;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Password is required")
    @Pattern(
            regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).+$",
            message = "Пароль должен содержать минимум одну цифру, одну заглавную и одну строчную букву"
    )
    @Size(min = 8, message = "Пароль должен быть не менее 8 символов")
    private String password;

    @NotBlank(message = "Phone number is required")
    private String phoneNumber;

    @NotBlank(message = "Account type is required")
    @Pattern(regexp = "EMPLOYER|APPLICANT", message = "Account type must be either EMPLOYER or APPLICANT")
    private String accountType;
}
