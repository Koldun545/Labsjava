package ru.dealercenter.repository;

import ru.dealercenter.domain.Customer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public class InMemoryCustomerRepository implements CustomerRepository {
    private final Set<Customer> customers = new HashSet<>();

    @Override
    public boolean add(Customer customer) { return customers.add(customer); }

    @Override
    public Optional<Customer> findById(String id) {
        for (Customer customer : customers) {
            if (customer.getId().equals(id)) return Optional.of(customer);
        }
        return Optional.empty();
    }

    @Override
    public List<Customer> findAll() { return new ArrayList<>(customers); }

    @Override
    public boolean removeById(String id) { return customers.removeIf(customer -> customer.getId().equals(id)); }
}
