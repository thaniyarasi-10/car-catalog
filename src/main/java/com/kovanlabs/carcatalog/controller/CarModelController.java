package com.kovanlabs.carcatalog.controller;

import com.kovanlabs.carcatalog.model.CarModel;
import com.kovanlabs.carcatalog.service.CarModelService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/cars")
public class CarModelController {

    private static final Logger log = LoggerFactory.getLogger(CarModelController.class);

    @Autowired
    private CarModelService service;

    @PostMapping
    public void createCar(@RequestBody CarModel car) {
        log.info("Creating car: {}", car);
        service.createCar(car);
        log.info("Car created successfully");
    }

    @GetMapping
    public List<CarModel> getAllCars() {
        log.info("Fetching all cars");
        List<CarModel> cars = service.getAllCars();
        log.info("Total cars fetched: {}", cars.size());
        return cars;
    }

    @GetMapping("/{id}")
    public CarModel getCar(@PathVariable Long id) {
        log.info("Fetching car with id: {}", id);
        CarModel car = service.getCarById(id);
        log.info("Car fetched: {}", car);
        return car;
    }

    @DeleteMapping("/{id}")
    public void deleteCar(@PathVariable Long id) {
        log.info("Deleting car with id: {}", id);
        service.deleteCar(id);
        log.info("Car deleted successfully");
    }
}