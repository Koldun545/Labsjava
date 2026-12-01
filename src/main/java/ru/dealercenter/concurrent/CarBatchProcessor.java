package ru.dealercenter.concurrent;

import ru.dealercenter.domain.Car;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

public class CarBatchProcessor {
    private static final Logger LOGGER = Logger.getLogger(CarBatchProcessor.class.getName());

    public void process(List<Car> cars, int threadCount) {
        if (threadCount < 1) throw new IllegalArgumentException("Число потоков должно быть положительным");
        ExecutorService executor = Executors.newFixedThreadPool(threadCount, runnable -> {
            Thread thread = new Thread(runnable);
            thread.setName("car-worker-" + thread.getId());
            return thread;
        });

        try {
            for (Car car : cars) {
                executor.submit(() -> processCar(car));
            }
        } finally {
            executor.shutdown();
            try {
                if (!executor.awaitTermination(30, TimeUnit.SECONDS)) {
                    executor.shutdownNow();
                }
            } catch (InterruptedException exception) {
                executor.shutdownNow();
                Thread.currentThread().interrupt();
                throw new IllegalStateException("Обработка была прервана", exception);
            }
        }
    }

    private void processCar(Car car) {
        LOGGER.info(() -> "Поток " + Thread.currentThread().getName()
                + " обрабатывает автомобиль " + car.getVin());
    }
}
