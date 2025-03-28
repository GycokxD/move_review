package kg.attractor.movie_review.service.impl;

import kg.attractor.movie_review.exceptions.ErrorResponseBody;
import kg.attractor.movie_review.service.ErrorService;
import org.springframework.stereotype.Service;
import org.springframework.validation.BindingResult;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class ErrorServiceImpl implements ErrorService {

    @Override
    public ErrorResponseBody makeResponse(Exception ex) {
        String message = ex.getMessage();
        return ErrorResponseBody.builder()
                .title(message)
                .response(Map.of("errors", List.of(message)))
                .build();
    }

    @Override
    public ErrorResponseBody MakeResponse(BindingResult bindingResult) {
        Map<String, List<String>> response = new HashMap<>();
        bindingResult.getFieldErrors().stream()
                .filter(err -> err.getDefaultMessage() != null)
                .forEach(err -> {
                    List<String> errors = new ArrayList<>();
                    errors.add(err.getDefaultMessage());
                    if(!response.containsKey(err.getField())) {
                        response.put(err.getField(), new ArrayList<>());
                    }
                });
        return ErrorResponseBody.builder()
                .title("Validation Error")
                .response(response)
                .build();
    }
}
