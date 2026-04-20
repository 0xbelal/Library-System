package models;


/**
 * Created by belal
 * on 4/19/26.
 */
import java.time.LocalDateTime;

public record Transaction(String action, String bookTitle, LocalDateTime timestamp) {
    @Override
    public String toString() {
        return String.format("[%s] %s: %s", timestamp.toString().substring(0, 19), action, bookTitle);
    }
}

