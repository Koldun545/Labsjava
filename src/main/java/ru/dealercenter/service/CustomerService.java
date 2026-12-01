package ru.dealercenter.service;

import ru.dealercenter.domain.Customer;
import ru.dealercenter.repository.CustomerRepository;
import java.util.List;
import java.util.Optional;
import java.util.Objects;

public class CustomerService {
    private final CustomerRepository repository;

    public CustomerService(CustomerRepository repository) { this.repository = Objects.requireNonNull(repository); }
    public boolean addCustomer(Customer customer) { return repository.add(customer); }
    public Optional<Customer> findCustomer(String id) { return repository.findById(id); }
    public List<Customer> getAllCustomers() { return repository.findAll(); }
    public boolean deleteCustomer(String id) { return repository.removeById(id); }
}
