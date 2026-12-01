package ru.dealercenter.repository;

import ru.dealercenter.domain.Car;
import ru.dealercenter.exception.DuplicateEntityException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class InMemoryCarRepository implements CarRepository {
    private final ConcurrentMap<String, Car> cars = new ConcurrentHashMap<>();

    @Override
    public void add(Car car) {
        if (cars.putIfAbsent(car.getVin(), car) != null) {
            throw new DuplicateEntityException("Автомобиль с VIN " + car.getVin() + " уже существует");
        }
    }

    @Override
    public Optional<Car> findByVin(String vin) { return Optional.ofNullable(cars.get(vin)); }

    @Override
    public List<Car> findByBrand(String brand) {
        List<Car> result = new ArrayList<>();
        for (Car car : cars.values()) {
            if (car.getBrand().equalsIgnoreCase(brand)) result.add(car);
        }
        return result;
    }

    @Override
    public boolean removeByVin(String vin) { return cars.remove(vin) != null; }

    @Override
    public List<Car> findAll() { return new ArrayList<>(cars.values()); }
}
