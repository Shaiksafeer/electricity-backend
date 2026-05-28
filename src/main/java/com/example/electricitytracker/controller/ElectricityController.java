package com.example.electricitytracker.controller;

import com.example.electricitytracker.entity.ElectricityData;
import com.example.electricitytracker.service.ElectricityService;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/electricity")

@CrossOrigin(origins = "http://localhost:5173")

public class ElectricityController {

    @Autowired
    private ElectricityService service;

    // ADD DATA

    @PostMapping("/add")
    public ElectricityData addData(
            @RequestBody ElectricityData data
    ) {

        return service.addData(data);
    }

    // GET ALL DATA

    @GetMapping("/all")
    public List<ElectricityData> getAllData() {

        return service.getAllData();
    }

    // UPDATE DATA

    @PutMapping("/update/{id}")
    public ElectricityData updateData(
            @PathVariable Long id,
            @RequestBody ElectricityData data
    ) {

        return service.updateData(id, data);
    }

    // DELETE DATA

    @DeleteMapping("/delete/{id}")
    public String deleteData(
            @PathVariable Long id
    ) {

        service.deleteData(id);

        return "Data deleted successfully";
    }
}