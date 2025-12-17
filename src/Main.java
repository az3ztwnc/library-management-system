import javax.swing.*;

/**
 * Main Entry Point
 */
public class Main {
    public static void main(String[] args) {
        // Test database connection
        if (!DatabaseManager.testConnection()) {
            JOptionPane.showMessageDialog(null,
                "Failed to connect to database!\n\n" +
                "Make sure:\n" +
                "1. MySQL is running (XAMPP)\n" +
                "2. Database 'librarydb' exists\n" +
                "3. MySQL Connector JAR is in lib/ folder",
                "Database Error",
                JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Launch application
        SwingUtilities.invokeLater(() -> {
            LibraryApp app = new LibraryApp();
            app.setVisible(true);
        });
    }
}
