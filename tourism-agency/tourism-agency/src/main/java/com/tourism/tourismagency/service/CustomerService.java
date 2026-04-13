package com.tourism.tourismagency.service;

import com.tourism.tourismagency.model.Customer;
import com.tourism.tourismagency.repository.CustomerRepository;
import com.tourism.tourismagency.patterns.CustomerBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;

// Design Pattern: Singleton — Spring instantiates this bean once via IoC container
// Design Principle: SRP — this class handles only customer-related business logic
@Service
public class CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    // Design Pattern: Builder (Creational)
    // CustomerBuilder constructs the Customer object step by step
    public Customer register(Customer formData) {
        Customer customer = new CustomerBuilder()
                .setName(formData.getName())
                .setEmail(formData.getEmail())
                .setPassword(passwordEncoder.encode(formData.getPassword()))
                .setPhone(formData.getPhone())
                .setRole("CUSTOMER")
                .build();
        return customerRepository.save(customer);
    }

    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    public Customer findByEmail(String email) {
        return customerRepository.findByEmail(email).orElse(null);
    }
}