package com.bank.ejaz.record;

public record CustomerSummary(
        int customerId,
        String name,
        String city,
        String customerType
) {

}
