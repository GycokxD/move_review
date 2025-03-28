package kg.attractor.movie_review.exceptions;

import java.util.NoSuchElementException;

public class EmailAlreadyExistsException extends NoSuchElementException {
    public EmailAlreadyExistsException() {
        super("Данная почта уже существует");
    }
}

