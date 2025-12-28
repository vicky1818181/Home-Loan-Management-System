package com.examly.springapp.service;

import com.examly.springapp.model.Customer;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class CustomerService {

    private static final List<Customer> customers = new ArrayList<>();
    private static long idCounter = 1;

    public Customer addCustomer(Customer customer) {
        customer.setId(idCounter++);
        customers.add(customer);
        return customer;
    }

    public List<Customer> getAllCustomers() {
        return customers;
    }

    public Customer getCustomerById(Long id) {
        return customers.stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public Customer updateCustomer(Long id, Customer customer) {
        Customer existing = getCustomerById(id);
        if (existing != null) {
            existing.setCustomerName(customer.getCustomerName());
            existing.setEmail(customer.getEmail());
            existing.setPhoneNumber(customer.getPhoneNumber());
            existing.setAddress(customer.getAddress());
            existing.setCreditScore(customer.getCreditScore());
        }
        return existing;
    }

    public Page<Customer> getCustomersWithPagination(int page, int size) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").ascending());

        int start = Math.min((int) pageable.getOffset(), customers.size());
        int end = Math.min(start + pageable.getPageSize(), customers.size());

        List<Customer> pageContent = customers.subList(start, end);

        return new PageImpl<>(pageContent, pageable, customers.size());
    }
}
