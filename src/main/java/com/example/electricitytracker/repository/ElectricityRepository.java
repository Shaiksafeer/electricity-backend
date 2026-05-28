package com.example.electricitytracker.repository;

import com.example.electricitytracker.entity.ElectricityData;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ElectricityRepository extends JpaRepository<ElectricityData, Long> {

}