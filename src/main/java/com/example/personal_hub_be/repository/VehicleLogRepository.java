package com.example.personal_hub_be.repository;

import com.example.personal_hub_be.entity.VehicleLog;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface VehicleLogRepository extends JpaRepository<VehicleLog, Long> {
    List<VehicleLog> findByVehicleIdOrderByLogDateDesc(Long vehicleId);
}
