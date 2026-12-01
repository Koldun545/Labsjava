package ru.dealercenter.app;

import ru.dealercenter.concurrent.CarBatchProcessor;
import ru.dealercenter.domain.Car;
import ru.dealercenter.domain.CarStatus;
import ru.dealercenter.repository.InMemoryCarRepository;
import ru.dealercenter.service.CarService;
import java.math.BigDecimal;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        CarService carService = new CarService(new InMemoryCarRepository());
        Car carOne = new Car("WVWZZZ1JZXW000001", "Volkswagen", "Golf", 2020,
                new BigDecimal("1500000.00"), CarStatus.AVAILABLE, null);
        Car carTwo = new Car("WBA8E9G50GNU00002", "BMW", "3 Series", 2022,
                new BigDecimal("3200000.00"), CarStatus.AVAILABLE, null);

        carService.addCar(carOne);
        carService.addCar(carTwo);

        System.out.println("Все автомобили:");
        carService.getAllCars().forEach(System.out::println);
        System.out.println("Поиск по марке BMW: " + carService.findByBrand("BMW"));

        System.out.println("Многопоточная обработка:");
        new CarBatchProcessor().process(carService.getAllCars(), 2);
    }
}
