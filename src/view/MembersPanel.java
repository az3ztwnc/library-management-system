package view;

import model.Member;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.List;

/**
 * Members Panel - CRUD interface for library members
 * Demonstrates: JTable, JScrollPane, GridLayout, BorderLayout, ActionListener
 */
public class MembersPanel extends JPanel {
    // Table components
    private JTable membersTable;
    private DefaultTableModel tableModel;
    private String[] columnNames = {"ID", "Full Name", "Phone", "Email"};

    // Form components
    private JTextField txtFullName, txtPhone, txtEmail, txtSearch;
    private JButton btnAdd, btnUpdate, btnDelete, btnSearch, btnRefresh;

    public MembersPanel() {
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
        membersTable = new JTable(tableModel);
        membersTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        membersTable.setRowHeight(35);
        membersTable.setShowGrid(false);
        membersTable.setIntercellSpacing(new Dimension(0, 0));
        membersTable.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        membersTable.setSelectionBackground(new Color(200, 230, 201));
        membersTable.setSelectionForeground(Color.BLACK);
        membersTable.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 13));
        membersTable.getTableHeader().setBackground(new Color(56, 142, 60));
        membersTable.getTableHeader().setForeground(Color.WHITE);
        membersTable.getTableHeader().setPreferredSize(new Dimension(0, 40));
        membersTable.getTableHeader().setBorder(BorderFactory.createEmptyBorder());

        // Add selection listener to populate form
        membersTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting() && membersTable.getSelectedRow() != -1) {
                populateFormFromTable();
            }
        });

        JScrollPane scrollPane = new JScrollPane(membersTable);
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
        JLabel titleLabel = new JLabel("👥 Member Details");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLabel.setForeground(new Color(56, 142, 60));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 15, 0));

        // Input fields panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 12, 12));
        inputPanel.setBackground(Color.WHITE);

        txtFullName = createStyledTextField();
        txtPhone = createStyledTextField();
        txtEmail = createStyledTextField();
        txtEmail.setToolTipText("Enter valid email address");

        inputPanel.add(createLabel("Full Name:"));
        inputPanel.add(txtFullName);
        inputPanel.add(createLabel("Phone:"));
        inputPanel.add(txtPhone);
        inputPanel.add(createLabel("Email:"));
        inputPanel.add(txtEmail);

        // Buttons panel
        JPanel buttonsPanel = new JPanel(new GridLayout(4, 1, 12, 12));
        buttonsPanel.setBackground(Color.WHITE);
        buttonsPanel.setBorder(BorderFactory.createEmptyBorder(15, 0, 0, 0));

        btnAdd = createButton("➕ Add Member", new Color(76, 175, 80));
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
        txtSearch.setToolTipText("Search by name or email");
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
        int row = membersTable.getSelectedRow();
        if (row >= 0) {
            txtFullName.setText(tableModel.getValueAt(row, 1).toString());
            txtPhone.setText(tableModel.getValueAt(row, 2).toString());
            txtEmail.setText(tableModel.getValueAt(row, 3).toString());
        }
    }

    // Methods to populate table
    public void populateTable(List<Member> members) {
        tableModel.setRowCount(0); // Clear existing data
        for (Member member : members) {
            Object[] row = {
                member.getId(),
                member.getFullName(),
                member.getPhone(),
                member.getEmail()
            };
            tableModel.addRow(row);
        }
    }

    // Getters for input values
    public String getFullNameInput() { return txtFullName.getText(); }
    public String getPhoneInput() { return txtPhone.getText(); }
    public String getEmailInput() { return txtEmail.getText(); }
    public String getSearchInput() { return txtSearch.getText(); }

    public int getSelectedMemberId() {
        int row = membersTable.getSelectedRow();
        return row >= 0 ? (int) tableModel.getValueAt(row, 0) : -1;
    }

    public void clearInputs() {
        txtFullName.setText("");
        txtPhone.setText("");
        txtEmail.setText("");
        membersTable.clearSelection();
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
