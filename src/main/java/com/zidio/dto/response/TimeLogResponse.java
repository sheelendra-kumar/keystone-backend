package com.zidio.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TimeLogResponse {

    private Long id;

    private Long workOrderId;
    private String workOrderTitle;

    private Long technicianId;
    private String technicianName;

    private OffsetDateTime startTime;
    private OffsetDateTime endTime;

    private String description;

    private OffsetDateTime createdAt;
}