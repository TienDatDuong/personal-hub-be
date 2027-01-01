package com.example.personal_hub_be.odo.response;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class VehicleResponse {
    private Long id;
    private String name;
    private String LicensePlate;
    private String currentOdo;
    private String ownerName; // Lấy từ bảng user_profiles thông qua quan hệ @ManyToOne
}
