package controller;

import dao.LoanDAO;
import dao.BookDAO;
import dao.MemberDAO;
import model.Loan;
import model.Book;
import model.Member;
import view.LoansPanel;
import javax.swing.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Controller for Loan operations
 * Connects View (LoansPanel) with DAO (LoanDAO, BookDAO, MemberDAO)
 * Handles loan and return operations
 */
public class LoanController {
    private LoansPanel view;
    private LoanDAO loanDao;
    private BookDAO bookDao;
    private MemberDAO memberDao;

    public LoanController(LoansPanel view) {
        this.view = view;
        this.loanDao = new LoanDAO();
        this.bookDao = new BookDAO();
        this.memberDao = new MemberDAO();
        
        // Attach event listeners to buttons
        this.view.setLoanButtonListener(e -> loanBook());
        this.view.setReturnButtonListener(e -> returnBook());
        this.view.setRefreshButtonListener(e -> refreshTable());
    }

    /**
     * Refreshes the table and combo boxes
     */
    public void refreshTable() {
        view.populateTable(loanDao.getAllLoans());
        loadBooksAndMembers();
    }

    /**
     * Loads books and members into combo boxes
     */
    private void loadBooksAndMembers() {
        List<Book> books = bookDao.getAllBooks();
        List<Member> members = memberDao.getAllMembers();
        view.populateBookComboBox(books);
        view.populateMemberComboBox(members);
    }

    /**
     * Processes a book loan
     */
    private void loanBook() {
        try {
            // Get selected book and member
            Book selectedBook = view.getSelectedBook();
            Member selectedMember = view.getSelectedMember();

            if (selectedBook == null) {
                JOptionPane.showMessageDialog(view, 
                    "Please select a book!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (selectedMember == null) {
                JOptionPane.showMessageDialog(view, 
                    "Please select a member!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Check if book is available
            if (selectedBook.getQuantity() <= 0) {
                JOptionPane.showMessageDialog(view, 
                    "This book is not available (quantity: 0)!", 
                    "Not Available", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Get dates
            LocalDate loanDate = view.getLoanDate();
            LocalDate dueDate = view.getDueDate();

            // Validate dates
            if (dueDate.isBefore(loanDate)) {
                JOptionPane.showMessageDialog(view, 
                    "Due date cannot be before loan date!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create loan
            Loan loan = new Loan(
                selectedBook.getId(),
                selectedMember.getId(),
                loanDate,
                dueDate
            );

            // Save to database
            if (loanDao.createLoan(loan)) {
                JOptionPane.showMessageDialog(view, 
                    "Book loaned successfully!\n" +
                    "Book: " + selectedBook.getTitle() + "\n" +
                    "Member: " + selectedMember.getFullName() + "\n" +
                    "Due: " + dueDate, 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(view, 
                    "Failed to create loan. Book might not be available.", 
                    "Error", 
                    JOptionPane.ERROR_MESSAGE);
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, 
                "Error: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }

    /**
     * Processes a book return
     */
    private void returnBook() {
        try {
            // Get selected loan ID
            int selectedLoanId = view.getSelectedLoanId();
            if (selectedLoanId == -1) {
                JOptionPane.showMessageDialog(view, 
                    "Please select an active loan to return!", 
                    "No Selection", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Check if loan is already returned
            String status = view.getSelectedLoanStatus();
            if ("RETURNED".equals(status)) {
                JOptionPane.showMessageDialog(view, 
                    "This book has already been returned!", 
                    "Already Returned", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Confirm return
            int confirm = JOptionPane.showConfirmDialog(view, 
                "Confirm return of this book?", 
                "Confirm Return", 
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                LocalDate returnDate = LocalDate.now();

                if (loanDao.returnBook(selectedLoanId, returnDate)) {
                    JOptionPane.showMessageDialog(view, 
                        "Book returned successfully!", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(view, 
                        "Failed to return book!", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                }
            }

        } catch (Exception e) {
            JOptionPane.showMessageDialog(view, 
                "Error: " + e.getMessage(), 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            e.printStackTrace();
        }
    }
}
