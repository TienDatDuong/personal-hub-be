package com.example.personal_hub_be.service;

import com.example.personal_hub_be.entity.VehicleLog;
import com.example.personal_hub_be.entity.Vehicles;
import com.example.personal_hub_be.odo.response.VehicleLogResponse;
import com.example.personal_hub_be.odo.response.VehicleResponse;
import com.example.personal_hub_be.repository.VehicleLogRepository;
import com.example.personal_hub_be.repository.VehicleRepository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class VehicleService {

    private final VehicleRepository vehicleRepository;
    private final VehicleLogRepository vehicleLogRepository;

    // 1. Lấy toàn bộ danh sách xe
    @Transactional(readOnly = true)
    public List<VehicleResponse> getAllVehicles(){
        return  vehicleRepository.findAll().stream()
                .map(this::mapToVehicleResponse)
                .toList();
    }

    // 2. Lấy chi tiết lịch sử đổ xăng / thay dầu theo ID xe
    @Transactional(readOnly = true)
    public List<VehicleLogResponse> getLogsByVehicleId(Long vehicleId) {
        if (!vehicleRepository.existsById(vehicleId)) {
            throw new RuntimeException("Không tìm thấy xe với ID: " + vehicleId);
        }
        return vehicleLogRepository.findByVehicleIdOrderByLogDateDesc(vehicleId).stream()
                .map(this::mapToLogResponse)
                .toList();
    }

    private VehicleResponse mapToVehicleResponse(Vehicles vehicle) {
        return VehicleResponse.builder()
                .id(vehicle.getId())
                .name(vehicle.getName())
                .LicensePlate(vehicle.getLicensePlate())
                .currentOdo(vehicle.getCurrentOdo().toString())
                .ownerName(vehicle.getUser().getFullName()) // Assuming Vehicles has a getOwner() method that returns a UserProfile entity
                .build();
    }

    private VehicleLogResponse mapToLogResponse(VehicleLog log) {
        return VehicleLogResponse.builder()
                .id(log.getId())
                .logType(log.getLogType())
                .logDate(log.getLogDate())
                .odoAtLog(log.getOdoAtLog())
                .cost(log.getCost())
                .notes(log.getNotes())
                .build();
    }


}
