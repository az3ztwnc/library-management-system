package view;

import javax.swing.*;
import java.awt.*;

/**
 * Main Application Frame
 * Uses JTabbedPane to organize different panels
 * Demonstrates: JFrame, JTabbedPane, BorderLayout
 */
public class MainFrame extends JFrame {
    private JTabbedPane tabbedPane;
    private BooksPanel booksPanel;
    private MembersPanel membersPanel;
    private LoansPanel loansPanel;

    public MainFrame() {
        initComponents();
    }

    private void initComponents() {
        // Frame settings
        setTitle("📚 Library Management System - Professional Edition");
        setSize(1400, 800);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null); // Center on screen
        
        // Set modern look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            // Customize UI defaults for modern appearance
            UIManager.put("TabbedPane.contentBorderInsets", new Insets(0, 0, 0, 0));
            UIManager.put("TabbedPane.tabsOverlapBorder", true);
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Create header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(25, 118, 210));
        headerPanel.setPreferredSize(new Dimension(0, 70));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
        
        JLabel titleLabel = new JLabel("📚 Library Management System");
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        
        JLabel subtitleLabel = new JLabel("Modern CRUD Application - MVC Architecture");
        subtitleLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        subtitleLabel.setForeground(new Color(200, 230, 255));
        
        JPanel titleContainer = new JPanel();
        titleContainer.setLayout(new BoxLayout(titleContainer, BoxLayout.Y_AXIS));
        titleContainer.setBackground(new Color(25, 118, 210));
        titleContainer.add(titleLabel);
        titleContainer.add(Box.createVerticalStrut(5));
        titleContainer.add(subtitleLabel);
        
        headerPanel.add(titleContainer, BorderLayout.WEST);

        // Create tabbed pane
        tabbedPane = new JTabbedPane(JTabbedPane.TOP);
        tabbedPane.setFont(new Font("Segoe UI", Font.BOLD, 15));
        tabbedPane.setBackground(new Color(245, 247, 250));
        tabbedPane.setBorder(BorderFactory.createEmptyBorder());

        // Create panels
        booksPanel = new BooksPanel();
        membersPanel = new MembersPanel();
        loansPanel = new LoansPanel();

        // Add panels to tabs with emojis
        tabbedPane.addTab("  📚 Books  ", booksPanel);
        tabbedPane.addTab("  👥 Members  ", membersPanel);
        tabbedPane.addTab("  📋 Loans  ", loansPanel);
        
        // Style tabs
        tabbedPane.setTabLayoutPolicy(JTabbedPane.SCROLL_TAB_LAYOUT);

        // Add components to frame
        setLayout(new BorderLayout());
        add(headerPanel, BorderLayout.NORTH);
        add(tabbedPane, BorderLayout.CENTER);

        // Add modern status bar
        JPanel statusBar = new JPanel(new BorderLayout());
        statusBar.setBackground(new Color(66, 66, 66));
        statusBar.setPreferredSize(new Dimension(0, 30));
        statusBar.setBorder(BorderFactory.createEmptyBorder(5, 15, 5, 15));
        
        JLabel statusLabel = new JLabel("✅ System Ready | Database Connected | MVC Architecture");
        statusLabel.setForeground(new Color(220, 220, 220));
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        
        JLabel versionLabel = new JLabel("v2.0 Professional Edition");
        versionLabel.setForeground(new Color(180, 180, 180));
        versionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        
        statusBar.add(statusLabel, BorderLayout.WEST);
        statusBar.add(versionLabel, BorderLayout.EAST);
        add(statusBar, BorderLayout.SOUTH);
    }

    public BooksPanel getBooksPanel() {
        return booksPanel;
    }

    public MembersPanel getMembersPanel() {
        return membersPanel;
    }

    public LoansPanel getLoansPanel() {
        return loansPanel;
    }
}
