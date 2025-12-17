import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

/**
 * Library Management Application - Simple UI
 */
public class LibraryApp extends JFrame {
    private JTable bookTable;
    private DefaultTableModel tableModel;
    private JTextField titleField, authorField, quantityField;

    public LibraryApp() {
        setTitle("Library Management System");
        setSize(800, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Main panel
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        // Table setup
        String[] columns = {"ID", "Title", "Author", "Quantity"};
        tableModel = new DefaultTableModel(columns, 0);
        bookTable = new JTable(tableModel);
        bookTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(bookTable);

        // Form panel
        JPanel formPanel = new JPanel(new GridLayout(4, 2, 5, 5));
        formPanel.setBorder(BorderFactory.createTitledBorder("Book Details"));
        
        formPanel.add(new JLabel("Title:"));
        titleField = new JTextField();
        formPanel.add(titleField);
        
        formPanel.add(new JLabel("Author:"));
        authorField = new JTextField();
        formPanel.add(authorField);
        
        formPanel.add(new JLabel("Quantity:"));
        quantityField = new JTextField();
        formPanel.add(quantityField);

        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        
        JButton addBtn = new JButton("Add Book");
        addBtn.addActionListener(e -> addBook());
        buttonPanel.add(addBtn);
        
        JButton updateBtn = new JButton("Update");
        updateBtn.addActionListener(e -> updateBook());
        buttonPanel.add(updateBtn);
        
        JButton deleteBtn = new JButton("Delete");
        deleteBtn.addActionListener(e -> deleteBook());
        buttonPanel.add(deleteBtn);
        
        JButton refreshBtn = new JButton("Refresh");
        refreshBtn.addActionListener(e -> loadBooks());
        buttonPanel.add(refreshBtn);

        formPanel.add(new JLabel());
        formPanel.add(buttonPanel);

        // Add components
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(formPanel, BorderLayout.SOUTH);
        
        add(mainPanel);
        
        // Load initial data
        loadBooks();
        
        // Table selection listener
        bookTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && bookTable.getSelectedRow() != -1) {
                int row = bookTable.getSelectedRow();
                titleField.setText(tableModel.getValueAt(row, 1).toString());
                authorField.setText(tableModel.getValueAt(row, 2).toString());
                quantityField.setText(tableModel.getValueAt(row, 3).toString());
            }
        });
    }

    private void loadBooks() {
        tableModel.setRowCount(0);
        List<Book> books = DatabaseManager.getAllBooks();
        for (Book book : books) {
            tableModel.addRow(new Object[]{
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getQuantity()
            });
        }
    }

    private void addBook() {
        String title = titleField.getText().trim();
        String author = authorField.getText().trim();
        String qtyStr = quantityField.getText().trim();

        if (title.isEmpty() || author.isEmpty() || qtyStr.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all fields!");
            return;
        }

        try {
            int quantity = Integer.parseInt(qtyStr);
            if (DatabaseManager.addBook(title, author, quantity)) {
                JOptionPane.showMessageDialog(this, "Book added successfully!");
                clearFields();
                loadBooks();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to add book!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quantity must be a number!");
        }
    }

    private void updateBook() {
        int row = bookTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to update!");
            return;
        }

        try {
            int id = (int) tableModel.getValueAt(row, 0);
            int quantity = Integer.parseInt(quantityField.getText().trim());
            
            if (DatabaseManager.updateBook(id, quantity)) {
                JOptionPane.showMessageDialog(this, "Book updated successfully!");
                loadBooks();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to update book!");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Quantity must be a number!");
        }
    }

    private void deleteBook() {
        int row = bookTable.getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(this, "Please select a book to delete!");
            return;
        }

        int confirm = JOptionPane.showConfirmDialog(this, 
            "Are you sure you want to delete this book?", 
            "Confirm Delete", 
            JOptionPane.YES_NO_OPTION);
        
        if (confirm == JOptionPane.YES_OPTION) {
            int id = (int) tableModel.getValueAt(row, 0);
            if (DatabaseManager.deleteBook(id)) {
                JOptionPane.showMessageDialog(this, "Book deleted successfully!");
                clearFields();
                loadBooks();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete book!");
            }
        }
    }

    private void clearFields() {
        titleField.setText("");
        authorField.setText("");
        quantityField.setText("");
        bookTable.clearSelection();
    }
}
