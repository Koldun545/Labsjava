package ru.dealercenter.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.dealercenter.domain.Customer;
import ru.dealercenter.repository.InMemoryCustomerRepository;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class CustomerServiceTest {
    private CustomerService customerService;
    private Customer customer;

    @BeforeEach
    void setUp() {
        customerService = new CustomerService(new InMemoryCustomerRepository());
        customer = new Customer("Иванов Иван Иванович", LocalDate.of(1990, 5, 10),
                "+79990000000", "ivanov@example.com", "Москва");
    }

    @Test
    void shouldAddAndFindCustomer() {
        assertTrue(customerService.addCustomer(customer));
        assertTrue(customerService.findCustomer(customer.getId()).isPresent());
    }

    @Test
    void shouldNotAddDuplicateCustomer() {
        assertTrue(customerService.addCustomer(customer));
        assertFalse(customerService.addCustomer(customer));
    }

    @Test
    void shouldRemoveCustomer() {
        customerService.addCustomer(customer);
        assertTrue(customerService.deleteCustomer(customer.getId()));
        assertTrue(customerService.findCustomer(customer.getId()).isEmpty());
    }
}
