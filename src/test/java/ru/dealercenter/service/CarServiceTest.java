package ru.dealercenter.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.dealercenter.domain.Car;
import ru.dealercenter.domain.CarStatus;
import ru.dealercenter.exception.DuplicateEntityException;
import ru.dealercenter.repository.InMemoryCarRepository;
import java.math.BigDecimal;
import static org.junit.jupiter.api.Assertions.*;

class CarServiceTest {
    private CarService carService;
    private Car car;

    @BeforeEach
    void setUp() {
        carService = new CarService(new InMemoryCarRepository());
        car = new Car("WVWZZZ1JZXW000001", "Volkswagen", "Golf", 2020,
                new BigDecimal("1500000.00"), CarStatus.AVAILABLE, null);
    }

    @Test
    void shouldAddAndFindCarByVin() {
        carService.addCar(car);
        assertTrue(carService.findByVin(car.getVin()).isPresent());
    }

    @Test
    void shouldFindCarsByBrandIgnoringCase() {
        carService.addCar(car);
        assertEquals(1, carService.findByBrand("volkswagen").size());
    }

    @Test
    void shouldDeleteCar() {
        carService.addCar(car);
        assertTrue(carService.deleteCar(car.getVin()));
        assertTrue(carService.findByVin(car.getVin()).isEmpty());
    }

    @Test
    void shouldRejectDuplicateVin() {
        carService.addCar(car);
        assertThrows(DuplicateEntityException.class, () -> carService.addCar(car));
    }

    @Test
    void shouldRejectInvalidVin() {
        assertThrows(IllegalArgumentException.class, () -> new Car("123", "Brand", "Model", 2020,
                BigDecimal.ONE, CarStatus.AVAILABLE, null));
    }
}
