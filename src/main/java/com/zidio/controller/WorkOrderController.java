package com.zidio.controller;

import com.zidio.constants.ApplicationConstants;
import com.zidio.dto.*;
import com.zidio.dto.request.AssignTechnicianRequest;
import com.zidio.dto.request.WorkOrderRequest;
import com.zidio.dto.request.WorkOrderStatusRequest;
import com.zidio.dto.response.WorkOrderResponse;
import com.zidio.entity.enums.WorkOrderStatus;
import com.zidio.service.WorkOrderService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/work-orders")
@AllArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class WorkOrderController {
    private final WorkOrderService workOrderService;

    @PostMapping("/create")
    @PreAuthorize("hasAuthority('CREATE_WO')")
    public ResponseEntity<ApiResponse<WorkOrderResponse>> createWorkOrder(@Valid @RequestBody WorkOrderRequest request) {
        WorkOrderResponse workOrder = workOrderService.createWorkOrder(request);
        ApiResponse<WorkOrderResponse> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                ApplicationConstants.WORK_ORDER_CREATED,
                workOrder,
                OffsetDateTime.now()
        );
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('UPDATE_WO')")
    public ResponseEntity<ApiResponse<WorkOrderResponse>> updateWorkOrder(@PathVariable Long id, @Valid @RequestBody WorkOrderRequest request) {
        WorkOrderResponse workOrder = workOrderService.updateWorkOrder(id, request);
        ApiResponse<WorkOrderResponse> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                ApplicationConstants.WORK_ORDER_UPDATE,
                workOrder,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

//    @PostMapping("/assign-technician")
//    @PreAuthorize("hasAuthority('ASSIGN_WO')")
//    public ResponseEntity<ApiResponse<WorkOrder>> assignTechnician(@Valid @RequestBody AssignTechnicianRequest request) {
//        WorkOrder workOrder = workOrderService.assignTechnician(request);
//        ApiResponse<WorkOrder> response = new ApiResponse<>(
//                true,
//                HttpStatus.OK.value(),
//                "Technician assigned successfully",
//                workOrder,
//                OffsetDateTime.now()
//        );
//        return ResponseEntity.ok(response);
//    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('VIEW_WO')")
    public ResponseEntity<ApiResponse<WorkOrderResponse>> getWorkOrderById(@PathVariable Long id) {
        WorkOrderResponse workOrder = workOrderService.getWorkOrderById(id);
        ApiResponse<WorkOrderResponse> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Work Order fetched successfully",
                workOrder,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/getAllWorkOrders")
    @PreAuthorize("hasAuthority('VIEW_WO')")
    public ResponseEntity<ApiResponse<List<WorkOrderResponse>>> getAllWorkOrders() {
        List<WorkOrderResponse> workOrders = workOrderService.getAllWorkOrders();
        ApiResponse<List<WorkOrderResponse>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Work Orders fetched successfully",
                workOrders,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/site/{siteId}")
    @PreAuthorize("hasAuthority('VIEW_WO')")
    public ResponseEntity<ApiResponse<List<WorkOrderResponse>>> getWorkOrdersBySiteId(@PathVariable Long siteId) {
        List<WorkOrderResponse> workOrders = workOrderService.getWorkOrdersBySiteId(siteId);
        ApiResponse<List<WorkOrderResponse>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Site Work Orders fetched successfully",
                workOrders,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/technician/{technicianId}")
    @PreAuthorize("hasAuthority('VIEW_WO')")
    public ResponseEntity<ApiResponse<List<WorkOrderResponse>>> getWorkOrdersByTechnicianId(@PathVariable Long technicianId) {
        List<WorkOrderResponse> workOrders = workOrderService.getWorkOrdersByTechnicianId(technicianId);
        ApiResponse<List<WorkOrderResponse>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Technician Work Orders fetched successfully",
                workOrders,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasAuthority('VIEW_WO')")
    public ResponseEntity<ApiResponse<List<WorkOrderResponse>>> getWorkOrdersByStatus(@PathVariable WorkOrderStatus status) {
        List<WorkOrderResponse> workOrders = workOrderService.getWorkOrdersByStatus(status);
        ApiResponse<List<WorkOrderResponse>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Work Orders fetched successfully",
                workOrders,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('DELETE_WO')")
    public ResponseEntity<ApiResponse<WorkOrderResponse>> deleteWorkOrder(@PathVariable Long id) {
        WorkOrderResponse workOrder = workOrderService.deleteWorkOrder(id);
        ApiResponse<WorkOrderResponse> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Work Order deleted successfully",
                workOrder,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @PostMapping("/assign-technician")
    @PreAuthorize("hasAuthority('ASSIGN_WO')")
    public ResponseEntity<ApiResponse<WorkOrderResponse>> assignTechnician(@Valid @RequestBody AssignTechnicianRequest request) {
        WorkOrderResponse responseData = workOrderService.assignTechnician(request.getWorkOrderId(), request.getTechnicianId());

        ApiResponse<WorkOrderResponse> response =
                new ApiResponse<>(
                        true,
                        HttpStatus.OK.value(),
                        "Technician assigned successfully",
                        responseData,
                        OffsetDateTime.now()
                );
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}/status")
    @PreAuthorize("hasAuthority('UPDATE_WO')")
    public ResponseEntity<ApiResponse<WorkOrderResponse>> updateWorkOrderStatus(@PathVariable Long id, @Valid @RequestBody WorkOrderStatusRequest request) {
        WorkOrderResponse workOrder = workOrderService.updateWorkOrderStatus(id, request);
        ApiResponse<WorkOrderResponse> response =
                new ApiResponse<>(
                        true,
                        HttpStatus.OK.value(),
                        ApplicationConstants.WORK_ORDER_STATUS_UPDATE,
                        workOrder,
                        OffsetDateTime.now()
                );
        return ResponseEntity.ok(response);
    }
}