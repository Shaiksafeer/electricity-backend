package com.example.electricitytracker.serviceimpl;

import com.example.electricitytracker.entity.ElectricityData;
import com.example.electricitytracker.repository.ElectricityRepository;
import com.example.electricitytracker.service.ElectricityService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ElectricityServiceImpl implements ElectricityService {

    @Autowired
    private ElectricityRepository repository;

    @Override
    public ElectricityData addData(ElectricityData data) {

        Double emission = data.getUnits() * 0.82;
        data.setEmission(emission);

        return repository.save(data);
    }

    @Override
    public List<ElectricityData> getAllData() {
        return repository.findAll();
    }

    @Override
    public ElectricityData updateData(Long id, ElectricityData data) {

        ElectricityData existingData = repository.findById(id).orElse(null);

        if (existingData != null) {

            existingData.setMonth(data.getMonth());
            existingData.setUnits(data.getUnits());
            existingData.setCost(data.getCost());

            Double emission = data.getUnits() * 0.82;
            existingData.setEmission(emission);

            return repository.save(existingData);
        }

        return null;
    }

    @Override
    public void deleteData(Long id) {

        repository.deleteById(id);
    }
}