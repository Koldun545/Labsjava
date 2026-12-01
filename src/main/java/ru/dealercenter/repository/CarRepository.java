package ru.dealercenter.repository;

import ru.dealercenter.domain.Car;
import java.util.List;
import java.util.Optional;

public interface CarRepository {
    void add(Car car);
    Optional<Car> findByVin(String vin);
    List<Car> findByBrand(String brand);
    boolean removeByVin(String vin);
    List<Car> findAll();
}
