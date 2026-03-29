package com.kovanlabs.carcatalog.dao;

import com.kovanlabs.carcatalog.model.CarModel;
import java.util.List;

public interface CarModelDAO {

    void save(CarModel car);

    List<CarModel> findAll();

    CarModel findById(Long id);

    void delete(Long id);
}