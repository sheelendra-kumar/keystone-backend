package com.zidio.service.impl;

import com.zidio.dto.request.AssignTechnicianRequest;
import com.zidio.dto.request.WorkOrderRequest;
import com.zidio.dto.request.WorkOrderStatusRequest;
import com.zidio.dto.response.SiteResponse;
import com.zidio.dto.response.TechnicianResponse;
import com.zidio.dto.response.WorkOrderResponse;
import com.zidio.entity.Site;
import com.zidio.entity.UserAuth;
import com.zidio.entity.WorkOrder;
import com.zidio.entity.enums.WorkOrderStatus;
import com.zidio.exception.InvalidWorkOrderStatusException;
import com.zidio.exception.SiteNotFoundException;
import com.zidio.exception.WorkOrderNotFoundException;
import com.zidio.repository.SiteRepository;
import com.zidio.repository.UserAuthRepository;
import com.zidio.repository.WorkOrderRepository;
import com.zidio.security.Role;
import com.zidio.service.WorkOrderService;
import lombok.AllArgsConstructor;
import org.hibernate.Hibernate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Service
@AllArgsConstructor
@Transactional
public class WorkOrderServiceImpl implements WorkOrderService {

    private final WorkOrderRepository workOrderRepository;
    private final SiteRepository siteRepository;
    private final UserAuthRepository userAuthRepository;

    @Override
    public WorkOrderResponse createWorkOrder(WorkOrderRequest request) {
        Site site = siteRepository.findById(request.getSiteId())
                .orElseThrow(() -> new SiteNotFoundException("Site Not Found with ID : " + request.getSiteId()));

        WorkOrder workOrder = new WorkOrder();

        workOrder.setTitle(request.getTitle());
        workOrder.setDescription(request.getDescription());
        workOrder.setPriority(request.getPriority());

        workOrder.setStatus(WorkOrderStatus.OPEN);
        workOrder.setSite(site);
        workOrder.setAssignedTechnician(null);

        OffsetDateTime now = OffsetDateTime.now();

        workOrder.setCreatedAt(now);
        workOrder.setUpdatedAt(now);

        WorkOrder savedWorkOrder = workOrderRepository.save(workOrder);
        return mapToResponse(savedWorkOrder);
    }

    private String uniqueWorkOrderId() {
        String uuid = String.valueOf(UUID.randomUUID());
        return uuid;
    }

    @Override
    public WorkOrderResponse updateWorkOrder(Long id, WorkOrderRequest request) {

        WorkOrder existingWorkOrder = workOrderRepository.findById(id)
                .orElseThrow(() -> new WorkOrderNotFoundException("Work Order Not Found with ID : " + id));

        Site site = siteRepository.findById(request.getSiteId())
                .orElseThrow(() -> new SiteNotFoundException("Site Not Found with ID : " + request.getSiteId()));

        existingWorkOrder.setTitle(request.getTitle());
        existingWorkOrder.setDescription(request.getDescription());
        existingWorkOrder.setPriority(request.getPriority());
        existingWorkOrder.setSite(site);

        // Status is NOT changed here
        // Assignment is NOT changed here

        existingWorkOrder.setUpdatedAt(OffsetDateTime.now());

        WorkOrder updatedWorkOrder = workOrderRepository.save(existingWorkOrder);

        return mapToResponse(updatedWorkOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public WorkOrderResponse getWorkOrderById(Long id) {
        WorkOrder workOrder = workOrderRepository.findById(id)
                .orElseThrow(() -> new WorkOrderNotFoundException("Work Order Not Found with Id : " + id));
        return mapToResponse(workOrder);
    }

    @Override
    @Transactional(readOnly = true)
    public List<WorkOrderResponse> getAllWorkOrders() {

        return workOrderRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<WorkOrderResponse> getWorkOrdersBySiteId(Long siteId) {
        siteRepository.findById(siteId)
                .orElseThrow(() -> new SiteNotFoundException("Site Not Found with ID : " + siteId));

        return workOrderRepository.findBySiteId(siteId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<WorkOrderResponse> getWorkOrdersByTechnicianId(Long technicianId) {
        return workOrderRepository
                .findByAssignedTechnicianId(technicianId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<WorkOrderResponse> getWorkOrdersByStatus(WorkOrderStatus status) {
        return workOrderRepository
                .findByStatus(status)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public WorkOrderResponse deleteWorkOrder(Long id) {
        WorkOrder existingWorkOrder = workOrderRepository.findById(id)
                .orElseThrow(() -> new WorkOrderNotFoundException("Work Order Not Found with ID : " + id));

        WorkOrderResponse response = mapToResponse(existingWorkOrder);

        workOrderRepository.delete(existingWorkOrder);

        return response;
    }

    @Override
    public WorkOrder assignTechnician(AssignTechnicianRequest request) {

        WorkOrder workOrder = workOrderRepository.findById(request.getWorkOrderId())
                .orElseThrow(() -> new WorkOrderNotFoundException("Work Order Not Found with ID : " + request.getWorkOrderId()));

        UserAuth technician = userAuthRepository.findById(request.getTechnicianId())
                .orElseThrow(() -> new RuntimeException("Technician Not Found with ID : " + request.getTechnicianId()));

        if (technician.getRole() != Role.TECHNICIAN) {
            throw new RuntimeException("User with ID " + request.getTechnicianId() + " is not a TECHNICIAN");
        }

        workOrder.setAssignedTechnician(technician);
        workOrder.setStatus(WorkOrderStatus.ASSIGNED);
        workOrder.setUpdatedAt(OffsetDateTime.now());

        WorkOrder savedWorkOrder = workOrderRepository.save(workOrder);
        Hibernate.initialize(savedWorkOrder.getSite());

        if (savedWorkOrder.getSite() != null) {
            Hibernate.initialize(savedWorkOrder.getSite().getCustomer());
        }

        if (savedWorkOrder.getAssignedTechnician() != null) {
            Hibernate.initialize(savedWorkOrder.getAssignedTechnician());
        }

        return savedWorkOrder;
    }

    @Override
    public WorkOrderResponse assignTechnician(Long workOrderId, Long technicianId) {
        WorkOrder workOrder = workOrderRepository.findById(workOrderId)
                .orElseThrow(() -> new WorkOrderNotFoundException("Work Order Not Found with Id : " + workOrderId));

        var technician = userAuthRepository.findById(technicianId)
                .orElseThrow(() -> new RuntimeException("Technician Not Found with Id : " + technicianId));

        workOrder.setAssignedTechnician(technician);
        workOrder.setUpdatedAt(OffsetDateTime.now());

        WorkOrder savedWorkOrder = workOrderRepository.save(workOrder);

        return mapToResponse(savedWorkOrder);
    }

    @Override
    public WorkOrderResponse updateWorkOrderStatus(Long id, WorkOrderStatusRequest request) {
        WorkOrder workOrder = workOrderRepository.findById(id)
                .orElseThrow(() -> new WorkOrderNotFoundException("Work Order Not Found with Id : " + id));

        WorkOrderStatus currentStatus = workOrder.getStatus();
        WorkOrderStatus newStatus = request.getStatus();

        if (!isValidStatusTransition(currentStatus, newStatus)) {
            throw new InvalidWorkOrderStatusException(
                    "Cannot change Work Order status from "
                            + currentStatus + " to " + newStatus
            );
        }
        workOrder.setStatus(newStatus);
        workOrder.setUpdatedAt(OffsetDateTime.now());

        WorkOrder savedWorkOrder = workOrderRepository.save(workOrder);

        return mapToResponse(savedWorkOrder);
    }
    private WorkOrderResponse mapToResponse(WorkOrder workOrder) {
        SiteResponse siteResponse = null;

        if (workOrder.getSite() != null) {
            Site site = workOrder.getSite();

            siteResponse = new SiteResponse(
                    site.getId(),
                    site.getSiteName(),
                    site.getAddress(),
                    site.getCity(),
                    site.getState(),
                    site.getPostalCode(),
                    site.getCountry(),
                    site.getPhone()
            );
        }
        TechnicianResponse technicianResponse = null;

        if (workOrder.getAssignedTechnician() != null) {
            var technician = workOrder.getAssignedTechnician();
            technicianResponse = new TechnicianResponse(
                    technician.getId(),
                    technician.getUserName(),
                    technician.getPhone(),
                    technician.getUserEmail()
            );
        }
        return new WorkOrderResponse(
                workOrder.getId(),
                workOrder.getTitle(),
                workOrder.getDescription(),
                workOrder.getStatus(),
                workOrder.getPriority(),
                siteResponse,
                technicianResponse,
                workOrder.getCreatedAt(),
                workOrder.getUpdatedAt()
        );
    }

    private boolean isValidStatusTransition(WorkOrderStatus currentStatus, WorkOrderStatus newStatus) {

        return switch (currentStatus) {

            case OPEN ->
                    newStatus == WorkOrderStatus.ASSIGNED || newStatus == WorkOrderStatus.CANCELLED;

            case ASSIGNED ->
                    newStatus == WorkOrderStatus.IN_PROGRESS || newStatus == WorkOrderStatus.IN_HOLD ||  newStatus == WorkOrderStatus.CANCELLED;

            case IN_HOLD ->
                    newStatus == WorkOrderStatus.IN_PROGRESS;

            case IN_PROGRESS ->
                    newStatus == WorkOrderStatus.COMPLETED || newStatus == WorkOrderStatus.IN_HOLD || newStatus == WorkOrderStatus.CANCELLED;

            case COMPLETED -> newStatus == WorkOrderStatus.CLOSED;

            case CLOSED, CANCELLED -> false;
        };
    }
}