package kg.attractor.movie_review.exceptions;

public class DuplicateApplicationException extends RuntimeException {
    public DuplicateApplicationException() {
        super("Вы уже откликались на эту вакансию");
    }
}
