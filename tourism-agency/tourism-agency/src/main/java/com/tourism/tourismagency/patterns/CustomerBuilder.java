package com.tourism.tourismagency.patterns;

import com.tourism.tourismagency.model.Customer;

// Design Pattern: Builder (Creational)
// Constructs a Customer object step by step
// instead of passing all fields into a constructor
public class CustomerBuilder {

    private String name;
    private String email;
    private String password;
    private String phone;
    private String role;

    public CustomerBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public CustomerBuilder setEmail(String email) {
        this.email = email;
        return this;
    }

    public CustomerBuilder setPassword(String password) {
        this.password = password;
        return this;
    }

    public CustomerBuilder setPhone(String phone) {
        this.phone = phone;
        return this;
    }

    public CustomerBuilder setRole(String role) {
        this.role = role;
        return this;
    }

    public Customer build() {
        Customer customer = new Customer();
        customer.setName(this.name);
        customer.setEmail(this.email);
        customer.setPassword(this.password);
        customer.setPhone(this.phone);
        customer.setRole(this.role);
        return customer;
    }
}