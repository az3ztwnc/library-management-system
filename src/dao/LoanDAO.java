package dao;

import model.Loan;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Loan entity
 * Handles all loan/return operations using JDBC PreparedStatement
 */
public class LoanDAO {

    /**
     * Retrieves all loans with book and member details
     * 
     * @return List of all loans
     */
    public List<Loan> getAllLoans() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT l.*, b.title as book_title, m.full_name as member_name " +
                     "FROM loans l " +
                     "JOIN books b ON l.book_id = b.id " +
                     "JOIN members m ON l.member_id = m.id " +
                     "ORDER BY l.id DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Loan loan = new Loan(
                    rs.getInt("id"),
                    rs.getInt("book_id"),
                    rs.getInt("member_id"),
                    rs.getDate("loan_date").toLocalDate(),
                    rs.getDate("due_date").toLocalDate(),
                    rs.getDate("return_date") != null ? rs.getDate("return_date").toLocalDate() : null,
                    rs.getString("status")
                );
                loan.setBookTitle(rs.getString("book_title"));
                loan.setMemberName(rs.getString("member_name"));
                loans.add(loan);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return loans;
    }

    /**
     * Creates a new loan and decreases book quantity
     * 
     * @param loan Loan object
     * @return true if loan created successfully
     */
    public boolean createLoan(Loan loan) {
        String sql = "INSERT INTO loans (book_id, member_id, loan_date, due_date, status) VALUES (?, ?, ?, ?, ?)";
        
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction
            
            // Insert loan
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setInt(1, loan.getBookId());
                pstmt.setInt(2, loan.getMemberId());
                pstmt.setDate(3, Date.valueOf(loan.getLoanDate()));
                pstmt.setDate(4, Date.valueOf(loan.getDueDate()));
                pstmt.setString(5, "ACTIVE");
                
                pstmt.executeUpdate();
            }
            
            // Decrease book quantity
            String updateQty = "UPDATE books SET quantity = quantity - 1 WHERE id = ? AND quantity > 0";
            try (PreparedStatement pstmt = conn.prepareStatement(updateQty)) {
                pstmt.setInt(1, loan.getBookId());
                int updated = pstmt.executeUpdate();
                
                if (updated == 0) {
                    conn.rollback();
                    return false; // No books available
                }
            }
            
            conn.commit(); // Commit transaction
            return true;
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Marks a loan as returned and increases book quantity
     * 
     * @param loanId Loan ID
     * @param returnDate Return date
     * @return true if return processed successfully
     */
    public boolean returnBook(int loanId, LocalDate returnDate) {
        Connection conn = null;
        try {
            conn = DBConnection.getConnection();
            conn.setAutoCommit(false); // Start transaction
            
            // Get book_id before updating
            int bookId = 0;
            String getBookSql = "SELECT book_id FROM loans WHERE id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(getBookSql)) {
                pstmt.setInt(1, loanId);
                ResultSet rs = pstmt.executeQuery();
                if (rs.next()) {
                    bookId = rs.getInt("book_id");
                }
            }
            
            // Update loan status
            String sql = "UPDATE loans SET return_date = ?, status = 'RETURNED' WHERE id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
                pstmt.setDate(1, Date.valueOf(returnDate));
                pstmt.setInt(2, loanId);
                pstmt.executeUpdate();
            }
            
            // Increase book quantity
            String updateQty = "UPDATE books SET quantity = quantity + 1 WHERE id = ?";
            try (PreparedStatement pstmt = conn.prepareStatement(updateQty)) {
                pstmt.setInt(1, bookId);
                pstmt.executeUpdate();
            }
            
            conn.commit(); // Commit transaction
            return true;
            
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            e.printStackTrace();
            return false;
        } finally {
            if (conn != null) {
                try {
                    conn.setAutoCommit(true);
                    conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    /**
     * Gets active loans (not returned yet)
     * 
     * @return List of active loans
     */
    public List<Loan> getActiveLoans() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT l.*, b.title as book_title, m.full_name as member_name " +
                     "FROM loans l " +
                     "JOIN books b ON l.book_id = b.id " +
                     "JOIN members m ON l.member_id = m.id " +
                     "WHERE l.status = 'ACTIVE' " +
                     "ORDER BY l.due_date ASC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Loan loan = new Loan(
                    rs.getInt("id"),
                    rs.getInt("book_id"),
                    rs.getInt("member_id"),
                    rs.getDate("loan_date").toLocalDate(),
                    rs.getDate("due_date").toLocalDate(),
                    null,
                    rs.getString("status")
                );
                loan.setBookTitle(rs.getString("book_title"));
                loan.setMemberName(rs.getString("member_name"));
                loans.add(loan);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return loans;
    }

    /**
     * Gets overdue loans
     * 
     * @return List of overdue loans
     */
    public List<Loan> getOverdueLoans() {
        List<Loan> loans = new ArrayList<>();
        String sql = "SELECT l.*, b.title as book_title, m.full_name as member_name " +
                     "FROM loans l " +
                     "JOIN books b ON l.book_id = b.id " +
                     "JOIN members m ON l.member_id = m.id " +
                     "WHERE l.status = 'ACTIVE' AND l.due_date < CURDATE() " +
                     "ORDER BY l.due_date ASC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            
            while (rs.next()) {
                Loan loan = new Loan(
                    rs.getInt("id"),
                    rs.getInt("book_id"),
                    rs.getInt("member_id"),
                    rs.getDate("loan_date").toLocalDate(),
                    rs.getDate("due_date").toLocalDate(),
                    null,
                    rs.getString("status")
                );
                loan.setBookTitle(rs.getString("book_title"));
                loan.setMemberName(rs.getString("member_name"));
                loans.add(loan);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return loans;
    }
}
