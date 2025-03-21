package kg.attractor.movie_review.exceptions;

public class ResumeNotFoundException extends RuntimeException {
    public ResumeNotFoundException() {
        super("Резюме не найдено");
    }
}