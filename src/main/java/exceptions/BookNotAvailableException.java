package exceptions;

/**
 * Created by belal
 * on 4/19/26.
 */
public class BookNotAvailableException extends RuntimeException {
    public BookNotAvailableException(String message) {
        super(message);
    }
}
