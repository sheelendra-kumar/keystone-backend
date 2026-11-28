package com.zidio.dto.request;

import com.zidio.entity.enums.WorkOrderStatus;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Request payload for updating work order status")
public class WorkOrderStatusRequest {

    @NotNull(message = "Work Order status is required")
    @Schema(description = "New status of the work order", requiredMode = Schema.RequiredMode.REQUIRED)
    private WorkOrderStatus status;
}