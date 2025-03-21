package kg.attractor.movie_review.exceptions;

public class CategoryNotFoundException extends RuntimeException {
    public CategoryNotFoundException() {
        super("Категория не найдена");
    }
}