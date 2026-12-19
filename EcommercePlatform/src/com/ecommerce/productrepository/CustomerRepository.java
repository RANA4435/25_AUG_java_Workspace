
package com.ecommerce.productrepository;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import com.ecommerce.model.Customer;

public class CustomerRepository {

    private Map<Integer, Customer> customers = new HashMap<>();

    // Add customer
    public void addCustomer(Customer customer) {
        customers.put(customer.getCustomerId(), customer);
    }

    // Search customer by ID
    public Customer findCustomerById(int customerId) {
        return customers.get(customerId);
    }

    // Get all customers
    public Collection<Customer> getAllCustomers() {
        return customers.values();
    }

    // Update customer address
    public boolean updateAddress(int customerId, String address) {
        Customer customer = customers.get(customerId);

        if (customer != null) {
            customer.setAddress(address);
            return true;
        }

        return false;
    }

    // Delete customer
    public boolean deleteCustomer(int customerId) {
        Customer customer = customers.remove(customerId);

        return customer != null;
    }

    // Check whether customer ID exists
    public boolean existsById(int customerId) {
        return customers.containsKey(customerId);
    }

    // Check whether email already exists
    public boolean existsByEmail(String email) {

        for (Customer customer : customers.values()) {

            if (customer.getEmail().equalsIgnoreCase(email)) {
                return true;
            }
        }

        return false;
    }
}
