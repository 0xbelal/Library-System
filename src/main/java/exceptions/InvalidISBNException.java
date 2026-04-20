package exceptions;

/**
 * Created by belal
 * on 4/19/26.
 */
public class InvalidISBNException extends RuntimeException {
    public InvalidISBNException(String message) {
        super(message);
    }
}
