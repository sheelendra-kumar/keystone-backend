package com.zidio.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class TimeLogRequest {
    @NotNull(message = "Work Order ID is required")
    private Long workOrderId;

    @NotNull(message = "Technician ID is required")
    private Long technicianId;

    @NotNull(message = "Start time is required")
    private OffsetDateTime startTime;

    private OffsetDateTime endTime;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

}
