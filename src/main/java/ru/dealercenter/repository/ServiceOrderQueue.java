package ru.dealercenter.repository;

import ru.dealercenter.domain.ServiceOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Queue;

public class ServiceOrderQueue {
    private final Queue<ServiceOrder> orders = new ArrayDeque<>();

    public void add(ServiceOrder order) { orders.offer(order); }
    public Optional<ServiceOrder> takeNext() { return Optional.ofNullable(orders.poll()); }
    public int size() { return orders.size(); }
    public List<ServiceOrder> findAll() { return new ArrayList<>(orders); }
}
