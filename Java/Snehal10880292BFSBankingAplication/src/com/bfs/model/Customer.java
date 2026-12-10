package com.bfs.model;
import java.util.Objects;
public class Customer {
    private int customerId;
    private String name, email, city, phone, customerType;
    public Customer(int customerId, String name, String email, String city, String phone, String customerType) {
        this.customerId=customerId; this.name=name; this.email=email; this.city=city; this.phone=phone; this.customerType=customerType;
    }
    public int getCustomerId(){return customerId;}
    public String getName(){return name;}
    public String getEmail(){return email;}
    public String getCity(){return city;}
    public String getPhone(){return phone;}
    public String getCustomerType(){return customerType;}
    public void setName(String name){this.name=name;}
    public void setCity(String city){this.city=city;}
    public void setEmail(String email){this.email=email;}
    public void setPhone(String phone){this.phone=phone;}
    public void setCustomerType(String type){this.customerType=type;}
    @Override public boolean equals(Object obj){return obj instanceof Customer && customerId==((Customer)obj).customerId;}
    @Override public int hashCode(){return Objects.hash(customerId);}
    @Override public String toString(){return customerId+" | "+name+" | "+email+" | "+city+" | "+phone+" | "+customerType;}
}
