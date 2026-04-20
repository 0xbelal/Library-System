package services;

/**
 * Created by belal
 * on 4/19/26.
 */

import models.Book;
import models.Transaction;
import repository.BookRepository;
import exceptions.BookNotFoundException;
import exceptions.BookNotAvailableException;
import interfaces.BookValidator;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;
public class LibraryService {
    private final BookRepository repository;
    private final LinkedList<Transaction> his = new LinkedList<>();
    public LibraryService() {
        this.repository = new BookRepository();
    }

    public void addBook(Book<String> book, BookValidator validator) throws Exception {
        if (!validator.validate(book)) {
            throw new Exception("[Error] : Check ISBN or publication year");
        }
        repository.save(book);
        logTransaction("ADD", book.getTitle());
    }
    public List<Book<String>> getAllBooks(){
        return repository.findAll();
    }
    public Book<String> getBookById(String id) throws BookNotFoundException {
        Book<String> book = repository.findById(id)
                .orElseThrow(() -> new BookNotFoundException("book with id " + id + " not found"));
        logTransaction("GET_BY_ID", book.getTitle());
        return book;
    }
    public void borrowBook(String id)
            throws BookNotFoundException, BookNotAvailableException {
        Book<String> book = getBookById(id);
        if (!book.isAvailable()) {
            throw new BookNotAvailableException("book is already borrowed");
        }
        repository.updateAvailability(id, false);
        logTransaction("BORROWED", book.getTitle());
    }
    public void returnBook(String id)
            throws BookNotFoundException {
        getBookById(id);
        repository.updateAvailability(id, true);
        logTransaction("RETURNED", getBookById(id).getTitle());
    }

    /*
       <<>> search by title

        public List<Book<String>> searchByTitle(String kyword) {
            List<Book<String>> res = new ArrayList<>();
            List<Book<String>> allBooks = repository.findAll();
            for(Book<String> b : allBooks){
                String title = b.getTitle().toLowerCase();
                String target = kyword.toLowerCase();
                if (title.contains(target)) {
                    res.add(b);
                }

            }
            return res;
        }
     */
    public List<Book<String>> searchByTitle(String title) {
        logTransaction("SEARCH_BY_TITLE", title);
        return repository.findAll().stream()
                .filter(b -> b.getTitle().toLowerCase().contains(title.toLowerCase()))
                .toList();
    }
    public List<Book<String>> searchByAuthor(String author) {
        logTransaction("SEARCH_BY_AUTHOR", author);
        return repository.findAll().stream()
                .filter(b -> b.getAuthor().toLowerCase().contains(author.toLowerCase()))
                .toList();
    }
    public List<Book<String>> getSortedBooks() {
        logTransaction("GET_SORTED_BOOKS_BY_PUBLICATION_YEAR", "All books");
        return repository.findAll().stream()
                .sorted()
                .toList();
    }
    private void logTransaction(String action, String title) {
        his.addLast(new Transaction(action, title, LocalDateTime.now()));
    }

    public void printHistory() {
        System.out.println("\n=== Transactions Log ===\n");
        if (his.isEmpty()) System.out.println("no transactions");
        his.forEach(System.out::println);
    }
}
