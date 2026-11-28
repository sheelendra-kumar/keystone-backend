package com.zidio.service.impl;

import com.zidio.dto.request.PartUsageRequest;
import com.zidio.dto.response.PartUsageResponse;
import com.zidio.entity.Part;
import com.zidio.entity.PartUsage;
import com.zidio.entity.WorkOrder;
import com.zidio.exception.PartNotFoundException;
import com.zidio.repository.PartRepository;
import com.zidio.repository.PartUsageRepository;
import com.zidio.repository.WorkOrderRepository;
import org.springframework.transaction.annotation.Transactional;
import com.zidio.service.PartUsageService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.OffsetDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
@Transactional
public class PartUsageServiceImpl implements PartUsageService {
    private final PartUsageRepository partUsageRepository;
    private final PartRepository partRepository;
    private final WorkOrderRepository workOrderRepository;

    @Override
    public PartUsageResponse usePart(PartUsageRequest request) {

        Part part = partRepository.findById(request.getPartId())
                .orElseThrow(() ->
                        new PartNotFoundException(
                                "Part Not Found with ID : " + request.getPartId()
                        ));

        WorkOrder workOrder = workOrderRepository.findById(request.getWorkOrderId())
                .orElseThrow(() ->
                        new RuntimeException(
                                "Work Order Not Found with ID : " + request.getWorkOrderId()
                        ));

        if (!Boolean.TRUE.equals(part.getActive())) {
            throw new RuntimeException("Part is not active");
        }

        if (part.getStockQuantity() < request.getQuantity()) {
            throw new RuntimeException(
                    "Insufficient stock. Available stock : "
                            + part.getStockQuantity()
            );
        }

        part.setStockQuantity(
                part.getStockQuantity() - request.getQuantity()
        );

        part.setUpdatedAt(OffsetDateTime.now());

        partRepository.save(part);

        PartUsage partUsage = new PartUsage();

        partUsage.setPart(part);
        partUsage.setWorkOrder(workOrder);
        partUsage.setQuantity(request.getQuantity());
        partUsage.setUsedAt(OffsetDateTime.now());

        PartUsage savedPartUsage = partUsageRepository.save(partUsage);

        return mapToResponse(savedPartUsage);
    }
    @Override
    @Transactional(readOnly = true)
    public List<PartUsageResponse> getByWorkOrder(Long workOrderId) {

        return partUsageRepository.findByWorkOrderId(workOrderId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }
    @Override
    @Transactional(readOnly = true)
    public List<PartUsageResponse> getByPart(Long partId) {

        return partUsageRepository.findByPartId(partId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private PartUsageResponse mapToResponse(PartUsage partUsage) {

        Part part = partUsage.getPart();
        WorkOrder workOrder = partUsage.getWorkOrder();

        return new PartUsageResponse(
                partUsage.getId(),
                part.getId(),
                part.getPartName(),
                part.getPartNumber(),
                workOrder.getId(),
                workOrder.getTitle(),
                partUsage.getQuantity(),
                partUsage.getUsedAt()
        );
    }
}
