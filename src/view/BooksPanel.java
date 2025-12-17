package view;

import model.Book;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Books Panel - CRUD interface for books
 * Demonstrates: JTable, JScrollPane, GridLayout, BorderLayout, ActionListener
 */
public class BooksPanel extends JPanel {
    // Table components
    private JTable booksTable;
    private DefaultTableModel tableModel;
    private String[] columnNames = {"ID", "Title", "Author", "Category", "ISBN", "Quantity"};

    // Form components
    private JTextField txtTitle, txtAuthor, txtCategory, txtIsbn, txtQuantity, txtSearch;
    private JButton btnAdd, btnUpdate, btnDelete, btnSearch, btnRefresh;

    public BooksPanel() {
        initComponents();
    }

    private void initComponents() {
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Create table
        tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make table read-only
            }
        };
        booksTable = new JTable(tableModel);
        booksTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        booksTable.setRowHeight(35);
        booksTable.setShowGrid(false);
        booksTable.setIntercellSpacing(new Dimension(0, 0));
        booksTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        booksTable.setSelectionBackground(new Color(227, 242, 253));
        booksTable.setSelectionForeground(Color.BLACK);
        
        // Modern table header
        booksTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        booksTable.getTableHeader().setBackground(new Color(25, 118, 210));
        booksTable.getTableHeader().setForeground(Color.WHITE);
        booksTable.getTableHeader().setPreferredSize(new Dimension(0, 40));
        booksTable.getTableHeader().setBorder(BorderFactory.createEmptyBorder());

        // Add selection listener to populate form
        booksTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && booksTable.getSelectedRow() != -1) {
                populateFormFromTable();
            }
        });

        JScrollPane scrollPane = new JScrollPane(booksTable);
        scrollPane.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224), 1),
            BorderFactory.createEmptyBorder(5, 5, 5, 5)
        ));
        scrollPane.setBackground(Color.WHITE);

        // Create form panel
        JPanel formPanel = createFormPanel();

        // Add components to main panel
        add(scrollPane, BorderLayout.CENTER);
        add(formPanel, BorderLayout.EAST);
    }

    private JPanel createFormPanel() {
        JPanel panel = new JPanel(new BorderLayout(15, 15));
        panel.setBackground(Color.WHITE);
        panel.setPreferredSize(new Dimension(400, 0));
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224), 1),
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        ));

        // Title label
        JLabel titleLabel = new JLabel("📚 Book Details");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(new Color(25, 118, 210));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));
        
        // Input fields panel
        JPanel inputPanel = new JPanel(new GridLayout(5, 2, 12, 12));
        inputPanel.setBackground(Color.WHITE);

        txtTitle = createStyledTextField();
        txtAuthor = createStyledTextField();
        txtCategory = createStyledTextField();
        txtIsbn = createStyledTextField();
        txtQuantity = createStyledTextField();

        inputPanel.add(createLabel("Title:"));
        inputPanel.add(txtTitle);
        inputPanel.add(createLabel("Author:"));
        inputPanel.add(txtAuthor);
        inputPanel.add(createLabel("Category:"));
        inputPanel.add(txtCategory);
        inputPanel.add(createLabel("ISBN:"));
        inputPanel.add(txtIsbn);
        inputPanel.add(createLabel("Quantity:"));
        inputPanel.add(txtQuantity);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new GridLayout(4, 1, 12, 12));
        buttonsPanel.setBackground(Color.WHITE);
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        btnAdd = createButton("➕ Add Book", new Color(76, 175, 80));
        btnUpdate = createButton("✏️ Update", new Color(33, 150, 243));
        btnDelete = createButton("🗑️ Delete", new Color(244, 67, 54));
        btnRefresh = createButton("🔄 Refresh", new Color(96, 125, 139));
        
        buttonsPanel.add(btnAdd);
        buttonsPanel.add(btnUpdate);
        buttonsPanel.add(btnDelete);
        buttonsPanel.add(btnRefresh);

        // Search panel
        JPanel searchPanel = new JPanel(new BorderLayout(8, 8));
        searchPanel.setBackground(new Color(245, 247, 250));
        searchPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224), 1),
            BorderFactory.createEmptyBorder(12, 12, 12, 12)
        ));
        
        JLabel searchLabel = new JLabel("🔍 Search:");
        searchLabel.setFont(new Font("Segoe UI", Font.BOLD, 12));
        txtSearch = createStyledTextField();
        txtSearch.setToolTipText("Search by title or author");
        btnSearch = createButton("Search", new Color(255, 152, 0));
        
        searchPanel.add(searchLabel, BorderLayout.WEST);
        searchPanel.add(txtSearch, BorderLayout.CENTER);
        searchPanel.add(btnSearch, BorderLayout.EAST);

        // Add to main panel
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(Color.WHITE);
        topPanel.add(titleLabel, BorderLayout.NORTH);
        topPanel.add(searchPanel, BorderLayout.CENTER);
        
        panel.add(topPanel, BorderLayout.NORTH);
        panel.add(inputPanel, BorderLayout.CENTER);
        panel.add(buttonsPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        return label;
    }

    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setBorderPainted(false);
        button.setPreferredSize(new Dimension(0, 40));
        
        // Hover effect
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor.darker());
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                button.setBackground(bgColor);
            }
        });
        return button;
    }
    
    private JTextField createStyledTextField() {
        JTextField field = new JTextField();
        field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(200, 200, 200), 1),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));
        field.setPreferredSize(new Dimension(0, 38));
        return field;
    }

    private void populateFormFromTable() {
        int row = booksTable.getSelectedRow();
        if (row >= 0) {
            txtTitle.setText(tableModel.getValueAt(row, 1).toString());
            txtAuthor.setText(tableModel.getValueAt(row, 2).toString());
            txtCategory.setText(tableModel.getValueAt(row, 3).toString());
            txtIsbn.setText(tableModel.getValueAt(row, 4).toString());
            txtQuantity.setText(tableModel.getValueAt(row, 5).toString());
        }
    }

    // Methods to populate table
    public void populateTable(List<Book> books) {
        tableModel.setRowCount(0); // Clear existing data
        for (Book book : books) {
            Object[] row = {
                book.getId(),
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                book.getIsbn(),
                book.getQuantity()
            };
            tableModel.addRow(row);
        }
    }

    // Getters for input values
    public String getTitleInput() { return txtTitle.getText(); }
    public String getAuthorInput() { return txtAuthor.getText(); }
    public String getCategoryInput() { return txtCategory.getText(); }
    public String getIsbnInput() { return txtIsbn.getText(); }
    public String getQuantityInput() { return txtQuantity.getText(); }
    public String getSearchInput() { return txtSearch.getText(); }

    public int getSelectedBookId() {
        int row = booksTable.getSelectedRow();
        return row >= 0 ? (int) tableModel.getValueAt(row, 0) : -1;
    }

    public void clearInputs() {
        txtTitle.setText("");
        txtAuthor.setText("");
        txtCategory.setText("");
        txtIsbn.setText("");
        txtQuantity.setText("");
        booksTable.clearSelection();
    }

    // Event listener setters
    public void setAddButtonListener(ActionListener listener) {
        btnAdd.addActionListener(listener);
    }

    public void setUpdateButtonListener(ActionListener listener) {
        btnUpdate.addActionListener(listener);
    }

    public void setDeleteButtonListener(ActionListener listener) {
        btnDelete.addActionListener(listener);
    }

    public void setSearchButtonListener(ActionListener listener) {
        btnSearch.addActionListener(listener);
    }

    public void setRefreshButtonListener(ActionListener listener) {
        btnRefresh.addActionListener(listener);
    }
}
