package com.kovanlabs.carcatalog.model;

import jakarta.persistence.*;

@Entity
@Table(name = "car_model")
public class CarModel {

    @Id
    private Long id;

    private String modelName;
    private String fuelType;
    private double price;

    public CarModel() {}

    public Long getId() {
        return id;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public String getFuelType() {
        return fuelType;
    }

    public void setFuelType(String fuelType) {
        this.fuelType = fuelType;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}