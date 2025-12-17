package view;

import model.Loan;
import model.Book;
import model.Member;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

/**
 * Loans Panel - Loan and Return interface
 * Demonstrates: JTable, JComboBox, JSpinner (dates), BorderLayout, ActionListener
 */
public class LoansPanel extends JPanel {
    // Table components
    private JTable loansTable;
    private DefaultTableModel tableModel;
    private String[] columnNames = {"ID", "Book Title", "Member Name", "Loan Date", "Due Date", "Return Date", "Status"};

    // Form components
    private JComboBox<Book> cmbBooks;
    private JComboBox<Member> cmbMembers;
    private JSpinner spnLoanDate, spnDueDate;
    private JButton btnLoan, btnReturn, btnRefresh;

    public LoansPanel() {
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
        loansTable = new JTable(tableModel);
        loansTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        loansTable.setRowHeight(35);
        loansTable.setShowGrid(false);
        loansTable.setIntercellSpacing(new Dimension(0, 0));
        loansTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        loansTable.setSelectionBackground(new Color(225, 190, 231));
        loansTable.setSelectionForeground(Color.BLACK);
        loansTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        loansTable.getTableHeader().setBackground(new Color(123, 31, 162));
        loansTable.getTableHeader().setForeground(Color.WHITE);
        loansTable.getTableHeader().setPreferredSize(new Dimension(0, 40));
        loansTable.getTableHeader().setBorder(BorderFactory.createEmptyBorder());

        JScrollPane scrollPane = new JScrollPane(loansTable);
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
        JLabel titleLabel = new JLabel("📝 Loan Management");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(new Color(123, 31, 162));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        // Loan form panel
        JPanel loanFormPanel = new JPanel(new GridLayout(4, 2, 12, 12));
        loanFormPanel.setBackground(Color.WHITE);
        loanFormPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(224, 224, 224), 1),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        cmbBooks = new JComboBox<>();
        cmbBooks.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbBooks.setPreferredSize(new Dimension(0, 38));
        
        cmbMembers = new JComboBox<>();
        cmbMembers.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        cmbMembers.setPreferredSize(new Dimension(0, 38));

        // Date spinners
        SpinnerDateModel loanDateModel = new SpinnerDateModel();
        spnLoanDate = new JSpinner(loanDateModel);
        JSpinner.DateEditor loanDateEditor = new JSpinner.DateEditor(spnLoanDate, "yyyy-MM-dd");
        spnLoanDate.setEditor(loanDateEditor);
        spnLoanDate.setValue(new java.util.Date());

        SpinnerDateModel dueDateModel = new SpinnerDateModel();
        spnDueDate = new JSpinner(dueDateModel);
        JSpinner.DateEditor dueDateEditor = new JSpinner.DateEditor(spnDueDate, "yyyy-MM-dd");
        spnDueDate.setEditor(dueDateEditor);
        // Set default due date to 14 days from now
        java.util.Calendar cal = java.util.Calendar.getInstance();
        cal.add(java.util.Calendar.DAY_OF_MONTH, 14);
        spnDueDate.setValue(cal.getTime());

        loanFormPanel.add(createLabel("Select Book:"));
        loanFormPanel.add(cmbBooks);
        loanFormPanel.add(createLabel("Select Member:"));
        loanFormPanel.add(cmbMembers);
        loanFormPanel.add(createLabel("Loan Date:"));
        loanFormPanel.add(spnLoanDate);
        loanFormPanel.add(createLabel("Due Date:"));
        loanFormPanel.add(spnDueDate);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new GridLayout(3, 1, 12, 12));
        buttonsPanel.setBackground(Color.WHITE);
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 15, 0));

        btnLoan = createButton("📤 Loan Book", new Color(76, 175, 80));
        btnReturn = createButton("📥 Return Book", new Color(255, 152, 0));
        btnRefresh = createButton("🔄 Refresh", new Color(96, 125, 139));
        
        buttonsPanel.add(btnLoan);
        buttonsPanel.add(btnReturn);
        buttonsPanel.add(btnRefresh);

        // Info panel
        JPanel infoPanel = new JPanel();
        infoPanel.setLayout(new BoxLayout(infoPanel, BoxLayout.Y_AXIS));
        infoPanel.setBackground(new Color(243, 229, 245));
        infoPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(186, 104, 200), 2),
            BorderFactory.createEmptyBorder(15, 15, 15, 15)
        ));

        JLabel infoLabel = new JLabel("<html><b style='color:#7B1FA2; font-size:13px'>ℹ️ Instructions:</b><br><br>" +
                "<span style='font-size:12px'>• Select book and member to create loan<br>" +
                "• Default loan period is 14 days<br>" +
                "• Select an ACTIVE loan to return<br>" +
                "• Book quantity updates automatically</span></html>");
        infoLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        infoPanel.add(infoLabel);

        // Add to main panel
        JPanel topSection = new JPanel(new BorderLayout());
        topSection.setBackground(Color.WHITE);
        topSection.add(titleLabel, BorderLayout.NORTH);
        topSection.add(loanFormPanel, BorderLayout.CENTER);
        
        panel.add(topSection, BorderLayout.NORTH);
        panel.add(buttonsPanel, BorderLayout.CENTER);
        panel.add(infoPanel, BorderLayout.SOUTH);

        return panel;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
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

    private JButton createButton(String text, Color bgColor) {
        JButton button = new JButton(text);
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Segoe UI", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return button;
    }

    // Methods to populate table
    public void populateTable(List<Loan> loans) {
        tableModel.setRowCount(0); // Clear existing data
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        
        for (Loan loan : loans) {
            Object[] row = {
                loan.getId(),
                loan.getBookTitle(),
                loan.getMemberName(),
                loan.getLoanDate().format(formatter),
                loan.getDueDate().format(formatter),
                loan.getReturnDate() != null ? loan.getReturnDate().format(formatter) : "Not Returned",
                loan.getStatus()
            };
            tableModel.addRow(row);
        }
    }

    // Populate combo boxes
    public void populateBookComboBox(List<Book> books) {
        cmbBooks.removeAllItems();
        for (Book book : books) {
            cmbBooks.addItem(book);
        }
    }

    public void populateMemberComboBox(List<Member> members) {
        cmbMembers.removeAllItems();
        for (Member member : members) {
            cmbMembers.addItem(member);
        }
    }

    // Getters
    public Book getSelectedBook() {
        return (Book) cmbBooks.getSelectedItem();
    }

    public Member getSelectedMember() {
        return (Member) cmbMembers.getSelectedItem();
    }

    public LocalDate getLoanDate() {
        java.util.Date date = (java.util.Date) spnLoanDate.getValue();
        return LocalDate.ofInstant(date.toInstant(), java.time.ZoneId.systemDefault());
    }

    public LocalDate getDueDate() {
        java.util.Date date = (java.util.Date) spnDueDate.getValue();
        return LocalDate.ofInstant(date.toInstant(), java.time.ZoneId.systemDefault());
    }

    public int getSelectedLoanId() {
        int row = loansTable.getSelectedRow();
        return row >= 0 ? (int) tableModel.getValueAt(row, 0) : -1;
    }

    public String getSelectedLoanStatus() {
        int row = loansTable.getSelectedRow();
        return row >= 0 ? tableModel.getValueAt(row, 6).toString() : "";
    }

    // Event listener setters
    public void setLoanButtonListener(ActionListener listener) {
        btnLoan.addActionListener(listener);
    }

    public void setReturnButtonListener(ActionListener listener) {
        btnReturn.addActionListener(listener);
    }

    public void setRefreshButtonListener(ActionListener listener) {
        btnRefresh.addActionListener(listener);
    }
}
