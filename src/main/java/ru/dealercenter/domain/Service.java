package ru.dealercenter.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class Service implements Identifiable {
    private final String name;
    private final BigDecimal price;
    private final int durationMinutes;

    public Service(String name, BigDecimal price, int durationMinutes) {
        this.name = Objects.requireNonNull(name, "name");
        this.price = Objects.requireNonNull(price, "price");
        if (price.signum() < 0 || durationMinutes < 0) {
            throw new IllegalArgumentException("Цена и длительность не могут быть отрицательными");
        }
        this.durationMinutes = durationMinutes;
    }

    @Override
    public String getId() { return name; }
    public String getName() { return name; }
    public BigDecimal getPrice() { return price; }
    public int getDurationMinutes() { return durationMinutes; }
}
