package com.delivery.food.Model;

import java.time.LocalDateTime;

public class Customer {

    private int customerId;
    private String firstName;
    private String lastName;
    private String email;
    private String mobile;
    private LocalDateTime createdAt;
    private boolean active;
    private String passwordHash;

    public Customer() {
    }

    // Constructor useful while INSERTING a new customer
    public Customer(String firstName,
                    String lastName,
                    String email,
                    String mobile,
                    String passwordHash) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.mobile = mobile;
        this.passwordHash = passwordHash;
    }

    // Constructor useful when reading a complete customer from DB
    public Customer(int customerId,
                    String firstName,
                    String lastName,
                    String email,
                    String mobile,
                    LocalDateTime createdAt,
                    boolean active,
                    String passwordHash) {

        this.customerId = customerId;
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.mobile = mobile;
        this.createdAt = createdAt;
        this.active = active;
        this.passwordHash = passwordHash;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", firstName='" + firstName + '\'' +
                ", lastName='" + lastName + '\'' +
                ", email='" + email + '\'' +
                ", mobile='" + mobile + '\'' +
                ", createdAt=" + createdAt +
                ", active=" + active +
                '}';
    }
}