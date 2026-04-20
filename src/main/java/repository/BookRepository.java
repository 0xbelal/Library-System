package repository;

import models.Book;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BookRepository {

    public void save(Book<String> book) {
        String sql = "INSERT INTO books(id, title, author, isbn, publicationYear, isAvailable) VALUES(?,?,?,?,?,?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, book.getId());
            pst.setInt(5, book.getPublicationYear());
            pst.setString(3, book.getAuthor());
            pst.setInt(6, book.isAvailable() ? 1 : 0);
            pst.setString(4, book.getIsbn());
            pst.setString(2, book.getTitle());

            pst.executeUpdate();
//            pst.executeQuery(sql);

            System.out.println("[DB] Book saved successfully: " + book.getTitle());

        } catch (SQLException e) {
            System.err.println("[DB Error] Error saving book: " + e.getMessage());
        }
    }

    public Optional<Book<String>> findById(String id) {
        String sql = "SELECT * FROM books WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {

            pst.setString(1, id);
            try (ResultSet res = pst.executeQuery()) {
                if (res.next()) {
                    Book<String> book = new Book<>(
                            res.getString("id"),
                            res.getString("title"),
                            res.getString("author"),
                            res.getString("isbn"),
                            res.getInt("publicationYear")
                    );
                    book.setAvailable(res.getInt("isAvailable") == 1);
                    return Optional.of(book);
                }
            }
        } catch (SQLException e) {
            System.err.println("[DB Error] Error finding book: " + e.getMessage());
        }
        return Optional.empty();
    }

    public void updateAvailability(String id, boolean isAvailable) {
        String sql = "UPDATE books SET isAvailable = ? WHERE id = ?";
        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, isAvailable ? 1 : 0);
            pst.setString(2, id);
            pst.executeUpdate();
        } catch (SQLException e) {
            System.err.println("[DB Error] Error updating status: " + e.getMessage());
        }
    }


    public List<Book<String>> findAll() {
        List<Book<String>> books = new ArrayList<>();
        String sql = "SELECT * FROM books";

        try (Connection conn = DatabaseConfig.getConnection();
             Statement st = conn.createStatement();
             ResultSet res = st.executeQuery(sql)) {

            while (res.next()) {
                Book<String> book = new Book<>(
                        res.getString("id"),
                        res.getString("title"),
                        res.getString("author"),
                        res.getString("isbn"),
                        res.getInt("publicationYear")
                );
                book.setAvailable(res.getInt("isAvailable") == 1);
                books.add(book);
            }
        } catch (SQLException e) {
            System.err.println("[DB Error] Error fetching books: " + e.getMessage());
        }
        return books;
    }
}