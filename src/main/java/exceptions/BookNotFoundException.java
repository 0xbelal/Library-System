package exceptions;

/**
 * Created by belal
 * on 4/19/26.
 */
public class BookNotFoundException extends RuntimeException {
    public BookNotFoundException(String message) {
        super(message);
    }
}
