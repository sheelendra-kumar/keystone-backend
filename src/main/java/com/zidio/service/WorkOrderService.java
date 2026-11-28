package com.zidio.service;

import com.zidio.dto.request.AssignTechnicianRequest;
import com.zidio.dto.request.WorkOrderRequest;
import com.zidio.dto.response.WorkOrderResponse;
import com.zidio.dto.request.WorkOrderStatusRequest;
import com.zidio.entity.WorkOrder;
import com.zidio.entity.enums.WorkOrderStatus;
import java.util.List;

public interface WorkOrderService {
    WorkOrderResponse createWorkOrder(WorkOrderRequest request);

    WorkOrderResponse updateWorkOrder(Long id, WorkOrderRequest request);

    WorkOrderResponse getWorkOrderById(Long id);

    List<WorkOrderResponse> getAllWorkOrders();

    List<WorkOrderResponse> getWorkOrdersBySiteId(Long siteId);

    List<WorkOrderResponse> getWorkOrdersByTechnicianId(Long technicianId);

    List<WorkOrderResponse> getWorkOrdersByStatus(WorkOrderStatus status);

    WorkOrderResponse deleteWorkOrder(Long id);

    WorkOrder assignTechnician(AssignTechnicianRequest request);

    WorkOrderResponse assignTechnician(Long workOrderId, Long technicianId);

    WorkOrderResponse updateWorkOrderStatus(Long id, WorkOrderStatusRequest request);
}