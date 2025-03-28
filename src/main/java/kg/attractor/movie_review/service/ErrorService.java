package kg.attractor.movie_review.service;

import kg.attractor.movie_review.exceptions.ErrorResponseBody;
import org.springframework.validation.BindingResult;

public interface ErrorService {
    ErrorResponseBody makeResponse(Exception ex);

    ErrorResponseBody MakeResponse(BindingResult bindingResult);
}
