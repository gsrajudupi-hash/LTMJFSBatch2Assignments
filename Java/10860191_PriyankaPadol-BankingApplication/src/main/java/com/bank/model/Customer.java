package com.bank.model;
 
import java.util.Objects;
 
public class Customer {
 
    // 1. Private fields (Encapsulation)
    private int customerId;
    private String name;
    private String email;
    private String city;
    private String phone;
    private String customerType;
 
    // 2. Default constructor
    public Customer() {
    }
 
    // 3. Parameterized constructor
    public Customer(int customerId, String name, String email,
                    String city, String phone, String customerType) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.city = city;
        this.phone = phone;
        this.customerType = customerType;
    }
 
    // 4. Getters and Setters
    public int getCustomerId() {
        return customerId;
    }
 
    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
 
    public String getName() {
        return name;
    }
 
    public void setName(String name) {
        this.name = name;
    }
 
    public String getEmail() {
        return email;
    }
 
    public void setEmail(String email) {
        this.email = email;
    }
 
    public String getCity() {
        return city;
    }
 
    public void setCity(String city) {
        this.city = city;
    }
 
    public String getPhone() {
        return phone;
    }
 
    public void setPhone(String phone) {
        this.phone = phone;
    }
 
    public String getCustomerType() {
        return customerType;
    }
 
    public void setCustomerType(String customerType) {
        this.customerType = customerType;
    }
 
    // 5. Override toString()
    @Override
    public String toString() {
        return "Customer{" +
                "customerId=" + customerId +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", city='" + city + '\'' +
                ", phone='" + phone + '\'' +
                ", customerType='" + customerType + '\'' +
                '}';
    }
 
    // 6. Override equals()
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
 
        if (!(obj instanceof Customer)) {
            return false;
        }
 
        Customer other = (Customer) obj;
 
        return customerId == other.customerId;
    }
 
    // 7. Override hashCode()
    @Override
    public int hashCode() {
        return Objects.hash(customerId);
    }
}
