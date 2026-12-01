package ru.dealercenter.repository;

import ru.dealercenter.domain.Customer;
import java.util.List;
import java.util.Optional;

public interface CustomerRepository {
    boolean add(Customer customer);
    Optional<Customer> findById(String id);
    List<Customer> findAll();
    boolean removeById(String id);
}
