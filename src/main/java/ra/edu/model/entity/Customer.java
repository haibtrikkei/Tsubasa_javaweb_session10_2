package ra.edu.model.entity;

import jakarta.validation.constraints.NotEmpty;

public class Customer {
    private Integer id;
    @NotEmpty(message = "Full name is empty!")
    private String fullName;
    @NotEmpty(message = "Phone number is empty!")
    private String phoneNumber;
    @NotEmpty(message = "Email is empty!")
    private String email;
    @NotEmpty(message = "Password is empty!")
    private String password;
    @NotEmpty(message = "Address is empty!")
    private String address;
    @NotEmpty(message = "Role is empty!")
    private String role;

    public Customer() {
    }

    public Customer(Integer id, String fullName, String phoneNumber, String email, String password, String address, String role) {
        this.id = id;
        this.fullName = fullName;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.password = password;
        this.address = address;
        this.role = role;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }
}
