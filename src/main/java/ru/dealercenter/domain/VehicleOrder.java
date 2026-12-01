package ru.dealercenter.domain;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.Objects;

public class VehicleOrder implements Identifiable {
    private final LocalDate orderDate;
    private final Customer customer;
    private final Car car;
    private final Employee manager;
    private final PaymentType paymentType;
    private final BigDecimal totalAmount;

    public VehicleOrder(LocalDate orderDate, Customer customer, Car car, Employee manager,
                        PaymentType paymentType, BigDecimal totalAmount) {
        this.orderDate = Objects.requireNonNull(orderDate, "orderDate");
        this.customer = Objects.requireNonNull(customer, "customer");
        this.car = Objects.requireNonNull(car, "car");
        this.manager = manager;
        this.paymentType = Objects.requireNonNull(paymentType, "paymentType");
        this.totalAmount = Objects.requireNonNull(totalAmount, "totalAmount");
        if (totalAmount.signum() < 0) throw new IllegalArgumentException("Сумма не может быть отрицательной");
    }

    @Override
    public String getId() { return orderDate + "|" + customer.getId() + "|" + car.getVin(); }
    public LocalDate getOrderDate() { return orderDate; }
    public Customer getCustomer() { return customer; }
    public Car getCar() { return car; }
    public Employee getManager() { return manager; }
    public PaymentType getPaymentType() { return paymentType; }
    public BigDecimal getTotalAmount() { return totalAmount; }
}
