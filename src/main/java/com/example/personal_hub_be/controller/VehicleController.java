package com.example.personal_hub_be.controller;

import com.example.personal_hub_be.odo.response.VehicleLogResponse;
import com.example.personal_hub_be.odo.response.VehicleResponse;
import com.example.personal_hub_be.service.VehicleService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequestMapping("/vehicles")
@RequiredArgsConstructor
public class VehicleController {
    private final VehicleService vehicleService;

    @GetMapping
    public ResponseEntity<List<VehicleResponse>> getAllVehicles() {
        return ResponseEntity.ok(vehicleService.getAllVehicles());
    }

    @GetMapping("/{vehicleId}/logs")
    public ResponseEntity<List<VehicleLogResponse>> getVehiclelogs(@PathVariable Long vehicleId) {
        return ResponseEntity.ok(vehicleService.getLogsByVehicleId(vehicleId));
    }
}
