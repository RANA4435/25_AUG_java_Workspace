
package com.ecommerce.productservice;

import java.util.Collection;

import com.ecommerce.model.Customer;
import com.ecommerce.productrepository.CustomerRepository;

import com.ecommerce.exception.DuplicateCustomerException;
import com.ecommerce.exception.CustomerNotFoundException;
import com.ecommerce.exception.InvalidInputException;

public class CustomerService {

    private CustomerRepository customerRepository;

    // Constructor injection
    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    // 1. Register Customer
    public void registerCustomer(Customer customer) {

        if (customer == null) {
            throw new InvalidInputException("Customer cannot be null");
        }

        if (customer.getCustomerId() <= 0) {
            throw new InvalidInputException("Invalid customer ID");
        }

        if (customerRepository.existsById(customer.getCustomerId())) {
            throw new DuplicateCustomerException(
                    "Customer already exists with ID: "
                    + customer.getCustomerId());
        }

        if (customer.getName() == null ||
                customer.getName().trim().isEmpty()) {
            throw new InvalidInputException("Customer name cannot be empty");
        }

        if (customer.getEmail() == null ||
                customer.getEmail().trim().isEmpty()) {
            throw new InvalidInputException("Email cannot be empty");
        }

        if (customerRepository.existsByEmail(customer.getEmail())) {
            throw new DuplicateCustomerException(
                    "Email already registered: " + customer.getEmail());
        }

        if (customer.getMobile() == null ||
                customer.getMobile().trim().isEmpty()) {
            throw new InvalidInputException("Mobile number cannot be empty");
        }

        if (customer.getAddress() == null ||
                customer.getAddress().trim().isEmpty()) {
            throw new InvalidInputException("Address cannot be empty");
        }

        customerRepository.addCustomer(customer);

        System.out.println("Customer registered successfully!");
    }

    // 2. View All Customers
    public void viewAllCustomers() {

        Collection<Customer> customers =
                customerRepository.getAllCustomers();

        if (customers.isEmpty()) {
            System.out.println("No customers available.");
            return;
        }

        for (Customer customer : customers) {
            System.out.println(customer);
        }
    }

    // 3. Search Customer By ID
    public Customer searchCustomerById(int customerId) {

        Customer customer =
                customerRepository.findCustomerById(customerId);

        if (customer == null) {
            throw new CustomerNotFoundException(
                    "Customer not found with ID: " + customerId);
        }

        return customer;
    }

    // 4. Update Customer Address
    public void updateCustomerAddress(int customerId, String newAddress) {

        if (newAddress == null || newAddress.trim().isEmpty()) {
            throw new InvalidInputException("Address cannot be empty");
        }

        boolean updated =
                customerRepository.updateAddress(customerId, newAddress);

        if (!updated) {
            throw new CustomerNotFoundException(
                    "Customer not found with ID: " + customerId);
        }

        System.out.println("Customer address updated successfully!");
    }

    // 5. Delete Customer
    public void deleteCustomer(int customerId) {

        boolean deleted =
                customerRepository.deleteCustomer(customerId);

        if (!deleted) {
            throw new CustomerNotFoundException(
                    "Customer not found with ID: " + customerId);
        }

        System.out.println("Customer deleted successfully!");
    }
}
