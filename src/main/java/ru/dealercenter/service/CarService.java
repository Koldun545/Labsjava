package ru.dealercenter.service;

import ru.dealercenter.domain.Car;
import ru.dealercenter.repository.CarRepository;
import java.util.List;
import java.util.Optional;
import java.util.Objects;

public class CarService {
    private final CarRepository repository;

    public CarService(CarRepository repository) { this.repository = Objects.requireNonNull(repository); }
    public void addCar(Car car) { repository.add(car); }
    public Optional<Car> findByVin(String vin) { return repository.findByVin(vin); }
    public List<Car> findByBrand(String brand) { return repository.findByBrand(brand); }
    public boolean deleteCar(String vin) { return repository.removeByVin(vin); }
    public List<Car> getAllCars() { return repository.findAll(); }
}
