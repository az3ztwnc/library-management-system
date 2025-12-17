package controller;

import dao.MemberDAO;
import model.Member;
import view.MembersPanel;
import javax.swing.*;

/**
 * Controller for Member operations
 * Connects View (MembersPanel) with DAO (MemberDAO)
 * Handles button click events and validates input
 */
public class MemberController {
    private MembersPanel view;
    private MemberDAO dao;

    public MemberController(MembersPanel view) {
        this.view = view;
        this.dao = new MemberDAO();
        
        // Attach event listeners to buttons
        this.view.setAddButtonListener(e -> addMember());
        this.view.setUpdateButtonListener(e -> updateMember());
        this.view.setDeleteButtonListener(e -> deleteMember());
        this.view.setSearchButtonListener(e -> searchMembers());
        this.view.setRefreshButtonListener(e -> refreshTable());
    }

    /**
     * Refreshes the table with all members from database
     */
    public void refreshTable() {
        view.populateTable(dao.getAllMembers());
    }

    /**
     * Adds a new member after validation
     */
    private void addMember() {
        try {
            // Get input from view
            String fullName = view.getFullNameInput();
            String phone = view.getPhoneInput();
            String email = view.getEmailInput();

            // Validate inputs
            if (fullName.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, 
                    "Full Name is required!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (email.trim().isEmpty() || !email.contains("@")) {
                JOptionPane.showMessageDialog(view, 
                    "Valid email is required!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (phone.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, 
                    "Phone number is required!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create member object
            Member member = new Member(fullName, phone, email);

            // Save to database
            if (dao.addMember(member)) {
                JOptionPane.showMessageDialog(view, 
                    "Member added successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                view.clearInputs();
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(view, 
                    "Failed to add member. Email might be duplicate.", 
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
     * Updates an existing member after validation
     */
    private void updateMember() {
        try {
            // Get selected member ID
            int selectedId = view.getSelectedMemberId();
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(view, 
                    "Please select a member to update!", 
                    "No Selection", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Get input from view
            String fullName = view.getFullNameInput();
            String phone = view.getPhoneInput();
            String email = view.getEmailInput();

            // Validate inputs
            if (fullName.trim().isEmpty()) {
                JOptionPane.showMessageDialog(view, 
                    "Full Name is required!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            if (email.trim().isEmpty() || !email.contains("@")) {
                JOptionPane.showMessageDialog(view, 
                    "Valid email is required!", 
                    "Validation Error", 
                    JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Create member object with ID
            Member member = new Member(selectedId, fullName, phone, email);

            // Update in database
            if (dao.updateMember(member)) {
                JOptionPane.showMessageDialog(view, 
                    "Member updated successfully!", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
                view.clearInputs();
                refreshTable();
            } else {
                JOptionPane.showMessageDialog(view, 
                    "Failed to update member!", 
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
     * Deletes a member after confirmation
     */
    private void deleteMember() {
        try {
            int selectedId = view.getSelectedMemberId();
            if (selectedId == -1) {
                JOptionPane.showMessageDialog(view, 
                    "Please select a member to delete!", 
                    "No Selection", 
                    JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Confirm deletion
            int confirm = JOptionPane.showConfirmDialog(view, 
                "Are you sure you want to delete this member?", 
                "Confirm Deletion", 
                JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                if (dao.deleteMember(selectedId)) {
                    JOptionPane.showMessageDialog(view, 
                        "Member deleted successfully!", 
                        "Success", 
                        JOptionPane.INFORMATION_MESSAGE);
                    view.clearInputs();
                    refreshTable();
                } else {
                    JOptionPane.showMessageDialog(view, 
                        "Failed to delete member!", 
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
     * Searches members by keyword
     */
    private void searchMembers() {
        String keyword = view.getSearchInput();
        if (keyword.trim().isEmpty()) {
            refreshTable();
        } else {
            view.populateTable(dao.searchMembers(keyword));
        }
    }
}
