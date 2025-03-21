package kg.attractor.movie_review.exceptions;

public class VacancyNotFoundException extends RuntimeException {
    public VacancyNotFoundException() {
        super("Вакансия не найдена");
    }
}
