package models;

public class Book<T> implements Comparable<Book<T>> {
    private T id;
    private String title;
    private String author;
    private String isbn;
    private int publicationYear;
    private boolean isAvailable;

    public Book(T id, String title, String author, String isbn, int publicationYear) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.publicationYear = publicationYear;
        this.isAvailable = true;
    }
    public T getId() { return id; }
    public String getTitle() {
        return title;
    }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public int getPublicationYear() { return publicationYear; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }

    @Override
    public int compareTo(Book<T> other) {
        return Integer.compare(this.publicationYear, other.getPublicationYear());    }

    @Override
    public String toString() {
        return String.format("[%s] Title[%s], Author[%s], Year[%d], ISBN[%s]  - %s",
                id, title, author, publicationYear, isbn, (isAvailable ? "Available" : "Borrowed"));
    }
}