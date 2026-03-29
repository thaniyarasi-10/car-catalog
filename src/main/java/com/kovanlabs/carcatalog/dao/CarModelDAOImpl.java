package com.kovanlabs.carcatalog.dao;

import com.kovanlabs.carcatalog.model.CarModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CarModelDAOImpl implements CarModelDAO {

    @PersistenceContext //inject an EntityManager
    private EntityManager entityManager;

    @Override
    public void save(CarModel car) {
        entityManager.persist(car);
    }

    @Override
    public List<CarModel> findAll() {
        return entityManager
                .createQuery("FROM CarModel", CarModel.class)
                .getResultList();
    }

    @Override
    public CarModel findById(Long id) {
        return entityManager.find(CarModel.class, id);
    }

    @Override
    public void delete(Long id) {
        CarModel car = entityManager.find(CarModel.class, id);
        if (car != null) {
            entityManager.remove(car);
        }
    }
}