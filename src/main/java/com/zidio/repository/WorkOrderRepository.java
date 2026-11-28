package com.zidio.repository;

import com.zidio.entity.WorkOrder;
import com.zidio.entity.enums.WorkOrderStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkOrderRepository extends JpaRepository<WorkOrder, Long> {
    List<WorkOrder> findBySiteId(Long siteId);
    List<WorkOrder> findByAssignedTechnicianId(Long technicianId);
    List<WorkOrder> findByStatus(WorkOrderStatus status);
    List<WorkOrder> findBySiteIdAndStatus(Long siteId, WorkOrderStatus status);

}
