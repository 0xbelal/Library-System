package presentation;

/**
 * Created by belal
 * on 4/19/26.
 */

import models.Book;
import services.LibraryService;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {
    private final LibraryService service;
    private final Scanner scanner;

    public ConsoleMenu() {
        this.service = new LibraryService();
        this.scanner = new Scanner(System.in);
    }
    public void start() {

        while (true) {
            displayOptions();
            String choice = scanner.nextLine();
            try {
                switch (choice) {
                    case "1" -> addNewBook();
                    case "2" -> displyAllBooks();
                    case "3" -> searchBookByTitle();
                    case "4" -> searchBookByAuthor();
                    case "5" -> borrowBook();
                    case "6" ->  returnBook();
                    case "7" -> showStatistics();
                    case "8" -> showBooksbyPublicationYear();
                    case "9" -> service.printHistory();
                    case "10" -> {
                        System.out.println("=== Exit ===");
                        return;
                    }
                    default -> System.out.println("[Error] : Invalid choice");
                }
            } catch (Exception e) {
                System.err.println("[Error] : " + e.getMessage());
            }
        }
    }
    private void displayOptions() {
        System.out.println("\n\n\n");
        System.out.print("""
            === Library Management System ===
                1. Add Book
                2. Display All Books
                3. Search Book by Title
                4. Search Books by Author
                5. Borrow Book
                6. Return Book
                7. Show Statistics
                8. Show Books by Publication Year
                9. Show Transactions Log
                10. Exit               
            ___________________________________
            Enter your choice:\s """);
    }

    private void addNewBook() throws Exception {
        System.out.println("\n====== Add new Book ======\n");
        System.out.print("id: "); String id = scanner.nextLine();
        System.out.print("title: "); String title = scanner.nextLine();
        System.out.print("author: "); String author = scanner.nextLine();
        System.out.print("ISBN: "); String isbn = scanner.nextLine();
        System.out.print("year: "); int year = Integer.parseInt(scanner.nextLine());

        service.addBook(new Book<>(id, title, author, isbn, year),
                (b) -> b.getIsbn().length() >= 10 && b.getPublicationYear() <= 2026);
        System.out.println("book added successfully....");
    }

    private  void displyAllBooks(){
        System.out.println("\n====== All Books ======\n");
        List<Book<String>> books = new ArrayList<>();
        books = service.getSortedBooks();
        for (Book<String> book : books) {
            System.out.println(book.toString());
        }
    }

    private void searchBookByTitle() {
        System.out.println("\n====== Search Book By Title ======\n");
        System.out.print("enter book title: ");
        String keyword = scanner.nextLine();
        var results = service.searchByTitle(keyword);
        if (results.isEmpty()) {
            System.out.println("there is no book with the title: " + keyword);
        } else {
            for (Book<?> book : results) {
                System.out.println(book.toString());
            }
        }
    }

    private void searchBookByAuthor() {
        System.out.println("\n====== Search Book By Author ======\n");
        System.out.print("enter book author: ");
        String keyword = scanner.nextLine();
        var results = service.searchByAuthor(keyword);
        if (results.isEmpty()) {
            System.out.println("there is no book with the author: " + keyword);
        } else {
            for (Book<?> book : results) {
                System.out.println(book.toString());
            }
        }
    }
    private void borrowBook() throws Exception {
        System.out.println("\n====== Borrow Book ======\n");
        System.out.print("enter book id : ");
        String id = scanner.nextLine();
        service.borrowBook(id);
        System.out.println("book borrowed successfully....");
    }

    private void returnBook() throws Exception {
        System.out.println("\n====== Return Book ======\n");
        System.out.print("enter book id : ");
        String id = scanner.nextLine();
        service.returnBook(id);
        System.out.println("book returned successfully....");
    }

    private void showBooksbyPublicationYear() throws Exception {
        System.out.println("\n====== Book By Publication Year ======\n");
        System.out.print("enter book publication year: ");
        int year =Integer.parseInt( scanner.nextLine());
        List<Book<String>> books = new ArrayList<>();
        books = service.getAllBooks();
        for (Book<String> book : books) {
            if(book.getPublicationYear() ==year) System.out.println(book.toString());
        }
    }
    private void showStatistics() {
        System.out.println("\n==========Statistics =============\n");
    }
}
