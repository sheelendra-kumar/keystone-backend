package com.zidio.dto.request;

import com.zidio.entity.enums.WorkOrderPriority;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Schema(description = "Request payload for creating or updating a work order")
public class WorkOrderRequest {

    @NotBlank(message = "Work order title is required")
    @Size(max = 200, message = "Work order title must not exceed 200 characters")
    @Schema(description = "Short title of the work order",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private String title;

    @Size(max = 1000, message = "Description must not exceed 1000 characters")
    @Schema(description = "Detailed description of the work to be performed")
    private String description;

    @NotNull(message = "Work order priority is required")
    @Schema(description = "Priority of the work order",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private WorkOrderPriority priority;

    @NotNull(message = "Site ID is required")
    @Schema(description = "ID of the site where the work needs to be performed",
            requiredMode = Schema.RequiredMode.REQUIRED)
    private Long siteId;
}