 
package com.bank.record;
 
public record CustomerRecord(
        int customerId,
        String name,
        String city,
        String customerType) {
 
    public CustomerRecord {
        if (customerId <= 0) {
            throw new IllegalArgumentException(
                    "Customer ID must be positive");
        }
 
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Customer name cannot be empty");
        }
 
        if (city == null || city.isBlank()) {
            throw new IllegalArgumentException(
                    "City cannot be empty");
        }
    }
    
    
}
 