package com.zidio.dto.response;

import com.zidio.dto.response.SiteResponse;
import com.zidio.dto.response.TechnicianResponse;
import com.zidio.entity.enums.WorkOrderPriority;
import com.zidio.entity.enums.WorkOrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class WorkOrderResponse {

    private Long id;

    private String title;

    private String description;

    private WorkOrderStatus status;

    private WorkOrderPriority priority;

    private SiteResponse site;

    private TechnicianResponse assignedTechnician;

    private OffsetDateTime createdAt;

    private OffsetDateTime updatedAt;
}