package kg.attractor.movie_review.dto;


import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegistrationDto {
    @NotBlank(message = "{NotEmpty}")
    private String name;

    @NotBlank(message = "{NotEmpty}")
    private String surname;

    @NotNull(message = "{NotEmpty}")
    @Min(value = 18, message = "{Min.registration.age}")
    private Integer age;

    @NotBlank(message = "{NotEmpty}")
    @Email(message = "{Email}")
    private String email;

    @NotBlank(message = "{NotEmpty}")
    @Pattern(regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z]).+$",
            message = "{Pattern.password}")
    @Size(min = 8, message = "{Size.password}")
    private String password;

    @NotBlank(message = "{NotEmpty}")
    private String phoneNumber;

    @NotBlank(message = "{NotEmpty}")
    @Pattern(regexp = "EMPLOYER|APPLICANT", message = "{Pattern.accountType}")
    private String accountType;
}
