package com.kovanlabs.carcatalog.service;

import com.kovanlabs.carcatalog.model.CarModel;
import java.util.List;

public interface CarModelService {

    void createCar(CarModel car);

    List<CarModel> getAllCars();

    CarModel getCarById(Long id);

    void deleteCar(Long id);
}