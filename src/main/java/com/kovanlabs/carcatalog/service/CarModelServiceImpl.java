package com.kovanlabs.carcatalog.service;

import com.kovanlabs.carcatalog.dao.CarModelDAO;
import com.kovanlabs.carcatalog.model.CarModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
@Service
public class CarModelServiceImpl implements CarModelService {

    @Autowired
    private CarModelDAO dao;

    @Override
    public void createCar(CarModel car) {
        dao.save(car);
    }

    @Override
    public List<CarModel> getAllCars() {
        return dao.findAll();
    }

    @Override
    public CarModel getCarById(Long id) {
        return dao.findById(id);
    }

    @Override
    public void deleteCar(Long id) {
        dao.delete(id);
    }
}