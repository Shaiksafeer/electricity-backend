package com.example.electricitytracker.service;

import com.example.electricitytracker.entity.ElectricityData;

import java.util.List;

public interface ElectricityService {

    ElectricityData addData(ElectricityData data);

    List<ElectricityData> getAllData();

    ElectricityData updateData(Long id, ElectricityData data);

    void deleteData(Long id);
}