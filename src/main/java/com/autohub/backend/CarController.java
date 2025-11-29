package com.autohub.backend;

import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@RestController
@RequestMapping("/cars")
public class CarController {

    private final List<Car> cars = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    public CarController() {
        // Add some sample data
        cars.add(new Car(idCounter.getAndIncrement(), "Toyota", "Corolla", 2018, 350000));
        cars.add(new Car(idCounter.getAndIncrement(), "Hyundai", "Elantra", 2020, 400000));
    }

    @GetMapping
    public List<Car> getAllCars() {
        return cars;
    }

    @PostMapping
    public Car addCar(@RequestBody Car car) {
        car.setId(idCounter.getAndIncrement());
        cars.add(car);
        return car;
    }
}
