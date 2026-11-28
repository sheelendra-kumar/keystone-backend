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
public class PartUsageResponse {

    private Long id;

    private Long partId;
    private String partName;
    private String partNumber;

    private Long workOrderId;
    private String workOrderTitle;

    private Integer quantity;

    private OffsetDateTime usedAt;
}