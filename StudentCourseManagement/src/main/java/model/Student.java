package model;

public class Student {
    private int id;
    private String nameString;
    private String email;
    private String phone;

    // Constructor
    public Student(int id, String nameString, String email, String phone) {
        this.id = id;
        this.nameString = nameString;
        this.email = email;
        this.phone = phone;
    }

    // Default constructor
    public Student() {
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNameString() {
        return nameString;  // Returning correct value
    }

    public void setNameString(String nameString) {
        this.nameString = nameString;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    @Override
    public String toString() {
        return "Student [id=" + id + ", nameString=" + nameString + ", email=" + email + ", phone=" + phone + "]";
    }

    public String getName() {
        return nameString;  // Return the actual name
    }
}
