package ru.dealercenter.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class ServiceOrder implements Identifiable {
    private final LocalDate requestDate;
    private final Customer customer;
    private final Car car;
    private final Employee mechanic;
    private final Service service;
    private final String description;
    private final BigDecimal cost;

    public ServiceOrder(LocalDate requestDate, Customer customer, Car car, Employee mechanic,
                        Service service, String description, BigDecimal cost) {
        this.requestDate = Objects.requireNonNull(requestDate, "requestDate");
        this.customer = Objects.requireNonNull(customer, "customer");
        this.car = Objects.requireNonNull(car, "car");
        this.mechanic = mechanic;
        this.service = Objects.requireNonNull(service, "service");
        this.description = description;
        this.cost = Objects.requireNonNull(cost, "cost");
        if (cost.signum() < 0) throw new IllegalArgumentException("Стоимость не может быть отрицательной");
    }

    @Override
    public String getId() { return requestDate + "|" + customer.getId() + "|" + car.getVin(); }
    public LocalDate getRequestDate() { return requestDate; }
    public Customer getCustomer() { return customer; }
    public Car getCar() { return car; }
    public Employee getMechanic() { return mechanic; }
    public Service getService() { return service; }
    public String getDescription() { return description; }
    public BigDecimal getCost() { return cost; }
}
