package model;

/**
 * Book POJO (Plain Old Java Object)
 * Represents a book entity in the library system
 */
public class Book {
    private int id;
    private String title;
    private String author;
    private String category;
    private String isbn;
    private int quantity;

    // Default constructor
    public Book() {
    }

    // Constructor with all fields except ID (for insertion)
    public Book(String title, String author, String category, String isbn, int quantity) {
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.quantity = quantity;
    }

    // Constructor with all fields including ID (for updates/display)
    public Book(int id, String title, String author, String category, String isbn, int quantity) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.isbn = isbn;
        this.quantity = quantity;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return title + " by " + author;
    }
}
