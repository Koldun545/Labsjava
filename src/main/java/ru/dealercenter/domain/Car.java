package ru.dealercenter.domain;

import java.math.BigDecimal;
import java.util.Objects;

public class Car implements Identifiable {
    private final String vin;
    private final String brand;
    private final String model;
    private final int productionYear;
    private final BigDecimal price;
    private final CarStatus status;
    private final Supplier supplier;

    public Car(String vin, String brand, String model, int productionYear,
               BigDecimal price, CarStatus status, Supplier supplier) {
        this.vin = Objects.requireNonNull(vin, "vin");
        this.brand = Objects.requireNonNull(brand, "brand");
        this.model = Objects.requireNonNull(model, "model");
        this.price = Objects.requireNonNull(price, "price");
        this.status = Objects.requireNonNull(status, "status");
        if (vin.length() != 17) throw new IllegalArgumentException("VIN должен содержать 17 символов");
        if (productionYear <= 1900) throw new IllegalArgumentException("Некорректный год выпуска");
        if (price.signum() <= 0) throw new IllegalArgumentException("Цена должна быть положительной");
        this.productionYear = productionYear;
        this.supplier = supplier;
    }

    @Override
    public String getId() { return vin; }
    public String getVin() { return vin; }
    public String getBrand() { return brand; }
    public String getModel() { return model; }
    public int getProductionYear() { return productionYear; }
    public BigDecimal getPrice() { return price; }
    public CarStatus getStatus() { return status; }
    public Supplier getSupplier() { return supplier; }

    @Override
    public String toString() {
        return "Car{VIN='%s', brand='%s', model='%s', year=%d, price=%s, status=%s}"
                .formatted(vin, brand, model, productionYear, price, status);
    }
}
