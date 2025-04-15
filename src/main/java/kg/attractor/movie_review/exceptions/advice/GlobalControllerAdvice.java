package kg.attractor.movie_review.exceptions.advice;

import jakarta.servlet.http.HttpServletRequest;
import kg.attractor.movie_review.exceptions.EmailAlreadyExistsException;
import kg.attractor.movie_review.exceptions.ErrorResponseBody;
import kg.attractor.movie_review.service.ErrorService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.ui.Model;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestControllerAdvice
@RequiredArgsConstructor
public class GlobalControllerAdvice {
    private final ErrorService errorService;

    @ExceptionHandler(NoSuchElementException.class)
    public String handleNoSuchElementException(Model model, HttpServletRequest request) {
        model.addAttribute("status", HttpStatus.NOT_FOUND.value());
        model.addAttribute("reason", HttpStatus.NOT_FOUND.getReasonPhrase());
        model.addAttribute("details", request);
        return "errors/error";
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public String validationHandler(Model model, HttpServletRequest request) {
        model.addAttribute("status", HttpStatus.BAD_REQUEST.value());
        model.addAttribute("reason", HttpStatus.BAD_REQUEST.getReasonPhrase());
        model.addAttribute("details", request);
        return "errors/error";
    }

    @ExceptionHandler(UsernameNotFoundException.class)
    public String handleUsernameNotFoundException(Model model, HttpServletRequest request) {
        model.addAttribute("status", HttpStatus.UNAUTHORIZED.value());
        model.addAttribute("reason", HttpStatus.UNAUTHORIZED.getReasonPhrase());
        model.addAttribute("details", request);
        return "errors/error";
    }

    @ExceptionHandler(AuthenticationException.class)
    public String handleAuthenticationException(Model model, HttpServletRequest request) {
        model.addAttribute("status", HttpStatus.UNAUTHORIZED.value());
        model.addAttribute("reason", HttpStatus.UNAUTHORIZED.getReasonPhrase());
        model.addAttribute("details", request);
        return "errors/error";
    }

    @ExceptionHandler(EmailAlreadyExistsException.class)
    public String handleEmailExistsException(Model model, HttpServletRequest request) {
        model.addAttribute("status", HttpStatus.BAD_REQUEST.value());
        model.addAttribute("reason", "Ошибка регистрации");
        model.addAttribute("details", "Email уже зарегистрирован");
        return "errors/error";
    }
}
