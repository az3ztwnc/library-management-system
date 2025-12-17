package controller;

import dao.BookDAO;
import model.Book;
import view.BooksPanel;
import javax.swing.*;

/**
 * Controller for Book operations
 * Connects View (BooksPanel) with DAO (BookDAO)
 * Handles button click events and validates input
 */
public class BookController {
    private BooksPanel view;
    private BookDAO dao;

    public BookController(BooksPanel view) {
        this.view = view;
        this.dao = new BookDAO();
        
        // Attach event listeners to buttons
        this.view.setAddButtonListener(e -> addBook());
        this.view.setUpdateButtonListener(e -> updateBook());
        this.view.setDeleteButtonListener(e -> deleteBook());
        this.view.setSearchButtonListener(e -> searchBooks());
        this.view.setRefreshButtonListener(e -> refreshTable());
    }

    /**
     * Refreshes the table with all books from database
     */
    public void refreshTable() {
        view.populateTable(dao.getAllBooks());
    }

    /**
     * Adds a new book after validation
     */
    private void addBook() {
        try {
            // Get input from view
            String title = view.getTitleInput();
            String author = view.getAuthorInput();
            String category = view.getCategoryInput();
            String isbn = view.getIsbnInput();
            String quantityStr = view.getQuantityInput();

            // Validate inputs
            if (title.trim().isEmpty() || author.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, 
                    "Title and Author are required!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (isbn.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, 
                    "ISBN is required!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            int quantity;
            try {
                quantity = Integer.parseInt(quantityStr);
                if (quantity < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(view, 
                    "Quantity must be a positive number!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create book object
            Book book = new Book(title, author, category, isbn, quantity);

            // Save to database
            if (dao.addBook(book)) {
                JOptionPane.showMessageDialog(view, 
                    "Book added successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                view.clearInputs();
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(view, 
                    "Failed to add book. ISBN might be duplicate.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, 
                "Error: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Updates an existing book after validation
     */
    private void updateBook() {
        try {
            // Get selected book ID
            int selectedId = view.getSelectedBookId();
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(view, 
                    "Please select a book to update!", 
                    "No Selection", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Get input from view
            String title = view.getTitleInput();
            String author = view.getAuthorInput();
            String category = view.getCategoryInput();
            String isbn = view.getIsbnInput();
            String quantityStr = view.getQuantityInput();

            // Validate inputs
            if (title.trim().isEmpty() || author.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, 
                    "Title and Author are required!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            int quantity;
            try {
                quantity = Integer.parseInt(quantityStr);
                if (quantity < 0) {
                    throw new NumberFormatException();
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(view, 
                    "Quantity must be a positive number!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create book object with ID
            Book book = new Book(selectedId, title, author, category, isbn, quantity);

            // Update in database
            if (dao.updateBook(book)) {
                JOptionPane.showMessageDialog(view, 
                    "Book updated successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                view.clearInputs();
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(view, 
                    "Failed to update book!", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, 
                "Error: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Deletes a book after confirmation
     */
    private void deleteBook() {
        try {
            int selectedId = view.getSelectedBookId();
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(view, 
                    "Please select a book to delete!", 
                    "No Selection", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Confirm deletion
            int confirm = JOptionPane.showConfirmDialog(view, 
                "Are you sure you want to delete this book?", 
                "Confirm Deletion", 
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (dao.deleteBook(selectedId)) {
                    JOptionPane.showMessageDialog(view, 
                        "Book deleted successfully!", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    view.clearInputs();
                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(view, 
                        "Failed to delete book!", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, 
                "Error: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
        }
    }

    /**
     * Searches books by keyword
     */
    private void searchBooks() {
        String keyword = view.getSearchInput();
        if (keyword.trim().isEmpty()) {
            refreshTable();
        } else {
            view.populateTable(dao.searchBooks(keyword));
        }
    }
}
