package interfaces;

import models.Book;

@FunctionalInterface
public interface BookValidator {
    boolean validate(Book<?> book);
}