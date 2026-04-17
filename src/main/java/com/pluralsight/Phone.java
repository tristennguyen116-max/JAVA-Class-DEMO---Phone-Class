package com.pluralsight;

public class Phone {
    String brand;
    String model;

    // Constructor
    public Phone(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    // Getters
    public String getBrand() {
        return brand;
    }

    public String getModel() {
        return model;
    }

    // Setters
    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setModel(String model) {
        this.model = model;
    }
}
