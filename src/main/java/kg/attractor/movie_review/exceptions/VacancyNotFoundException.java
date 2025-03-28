package kg.attractor.movie_review.exceptions;

import java.util.NoSuchElementException;

public class VacancyNotFoundException extends NoSuchElementException {
    public VacancyNotFoundException() {
        super("Вакансия не найдена");
    }
}
