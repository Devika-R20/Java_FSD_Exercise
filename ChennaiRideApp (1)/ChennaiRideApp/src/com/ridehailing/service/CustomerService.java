
package com.ridehailing.service;

import com.ridehailing.model.common.Money;
import com.ridehailing.model.user.Customer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class CustomerService {

    private final List<Customer> customers;

    public CustomerService() {
        this.customers = new ArrayList<>();
    }

    public void registerCustomer(Customer customer) {

        if (customer == null) {
            throw new IllegalArgumentException(
                    "Customer cannot be null");
        }

        if (customers.contains(customer)) {
            throw new IllegalStateException(
                    "Customer is already registered");
        }

        customers.add(customer);
    }

    public void topUpWallet(Customer customer, Money amount) {

        validateCustomer(customer);

        if (amount == null ||
                amount.isEqualTo(Money.zero())) {
            throw new IllegalArgumentException(
                    "Top-up amount must be positive");
        }

        customer.topUpWallet(amount);
    }

    public void addOutstandingFees(Customer customer, Money amount) {

        validateCustomer(customer);

        if (amount == null) {
            throw new IllegalArgumentException(
                    "Fee amount cannot be null");
        }

        customer.addOutstandingFees(amount);
    }

    public void payOutstandingFees(Customer customer, Money amount) {

        validateCustomer(customer);

        if (amount == null ||
                amount.isEqualTo(Money.zero())) {
            throw new IllegalArgumentException(
                    "Payment amount must be positive");
        }

        customer.payOutstandingFees(amount);
    }

    public List<Customer> getAllCustomers() {
        return Collections.unmodifiableList(customers);
    }

    public Customer findCustomerById(String customerId) {

        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException(
                    "Customer ID cannot be empty");
        }

        for (Customer customer : customers) {
            if (customer.getId().equals(customerId)) {
                return customer;
            }
        }

        return null;
    }

    private void validateCustomer(Customer customer) {

        if (customer == null || !customers.contains(customer)) {
            throw new IllegalArgumentException(
                    "Customer is not registered");
        }
    }
}
