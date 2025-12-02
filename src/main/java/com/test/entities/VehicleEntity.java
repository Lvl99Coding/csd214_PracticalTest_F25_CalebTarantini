package com.test.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "vehicle_entity")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class VehicleEntity {
    @Id
    @GeneratedValue
    @Column(name = "id", nullable = false)
    private Long id;

    @Column(name = "make", nullable = false)
    public String make;

    @Column(name = "model")
    public String model;

    @Column(name = "year", nullable = false)
    public int year;

    public VehicleEntity() {

    }

    public VehicleEntity(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getMake() {
        return make;
    }

    public void setMake(String make) {
        this.make = make;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }
}
