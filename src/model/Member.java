package model;

/**
 * Member POJO (Plain Old Java Object)
 * Represents a library member entity
 */
public class Member {
    private int id;
    private String fullName;
    private String phone;
    private String email;

    // Default constructor
    public Member() {
    }

    // Constructor without ID (for insertion)
    public Member(String fullName, String phone, String email) {
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
    }

    // Constructor with all fields (for updates/display)
    public Member(int id, String fullName, String phone, String email) {
        this.id = id;
        this.fullName = fullName;
        this.phone = phone;
        this.email = email;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return fullName + " (" + email + ")";
    }
}
