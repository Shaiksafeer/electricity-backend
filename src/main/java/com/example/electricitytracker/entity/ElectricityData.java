package com.example.electricitytracker.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class ElectricityData {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String month;

    private Double units;

    private Double cost;

    private Double emission;

    // Default Constructor
    public ElectricityData() {
    }

    // Parameterized Constructor
    public ElectricityData(String month, Double units, Double cost, Double emission) {
        this.month = month;
        this.units = units;
        this.cost = cost;
        this.emission = emission;
    }

    // Getter for id
    public Long getId() {
        return id;
    }

    // Setter for id
    public void setId(Long id) {
        this.id = id;
    }

    // Getter for month
    public String getMonth() {
        return month;
    }

    // Setter for month
    public void setMonth(String month) {
        this.month = month;
    }

    // Getter for units
    public Double getUnits() {
        return units;
    }

    // Setter for units
    public void setUnits(Double units) {
        this.units = units;
    }

    // Getter for cost
    public Double getCost() {
        return cost;
    }

    // Setter for cost
    public void setCost(Double cost) {
        this.cost = cost;
    }

    // Getter for emission
    public Double getEmission() {
        return emission;
    }

    // Setter for emission
    public void setEmission(Double emission) {
        this.emission = emission;
    }
}