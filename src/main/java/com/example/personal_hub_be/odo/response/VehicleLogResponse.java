package com.example.personal_hub_be.odo.response;

import com.example.personal_hub_be.entity.LogType;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder

public class VehicleLogResponse {
    private Long id;
    private LogType logType;
    private LocalDate logDate;
    private Integer odoAtLog;
    private BigDecimal cost;
    private String notes;
}
