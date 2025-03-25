package kg.attractor.movie_review.exceptions;

public class EmailAlreadyExistsException extends RuntimeException {
    public EmailAlreadyExistsException() {
        super("Данная почта уже существует");
    }
}

