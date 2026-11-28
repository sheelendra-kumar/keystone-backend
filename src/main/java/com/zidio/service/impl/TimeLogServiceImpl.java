package com.zidio.service.impl;

import com.zidio.dto.request.TimeLogRequest;
import com.zidio.dto.response.TimeLogResponse;
import com.zidio.entity.TimeLog;
import com.zidio.exception.*;
import com.zidio.repository.TimeLogRepository;
import com.zidio.repository.UserAuthRepository;
import com.zidio.repository.WorkOrderRepository;
import com.zidio.service.TimeLogService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.zidio.entity.WorkOrder;
import com.zidio.entity.UserAuth;

import java.time.OffsetDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
@Transactional
public class TimeLogServiceImpl implements TimeLogService {
    private final TimeLogRepository timeLogRepository;
    private final WorkOrderRepository workOrderRepository;
    private final UserAuthRepository userAuthRepository;
    @Override
    public TimeLogResponse createTimeLog(TimeLogRequest request) {
        WorkOrder workOrder = workOrderRepository.findById(request.getWorkOrderId())
                .orElseThrow(() -> new WorkOrderNotFoundException("Work Order Not Found with ID : " + request.getWorkOrderId()));

        UserAuth technician = userAuthRepository.findById(request.getTechnicianId())
                .orElseThrow(() -> new TechnicianNotFoundException("Technician Not Found with ID : " + request.getTechnicianId()));

        if(!"TECHNICIAN".equalsIgnoreCase(technician.getRole().name())){
            throw new InvalidTechnicianException("Selected user is not technician ");
        }

        if(request.getEndTime() != null && request.getEndTime().isBefore(request.getStartTime())){
            throw new InvalidTimeLogException("End time cannot be before start time");
        }

        TimeLog timeLog = new TimeLog();
        timeLog.setWorkOrder(workOrder);
        timeLog.setTechnician(technician);
        timeLog.setStartTime(request.getStartTime());
        timeLog.setEndTime(request.getEndTime());
        timeLog.setDescription(request.getDescription());
        timeLog.setCreatedAt(OffsetDateTime.now());

        TimeLog savesTimeLog = timeLogRepository.save(timeLog);

        return mapToResponse(savesTimeLog);
    }

    @Override
    @Transactional(readOnly = true)
    public TimeLogResponse getTimeLogById(Long id) {
        TimeLog timeLog = timeLogRepository.findById(id)
                .orElseThrow(()-> new TimeLogNotFoundException("Time Log Not Found with ID "+id));
        return mapToResponse(timeLog);
    }

    @Override
    @Transactional(readOnly = true)
    public List<TimeLogResponse> getByWorkOrder(Long workOrderId) {
        return timeLogRepository.findByWorkOrderId(workOrderId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<TimeLogResponse> getByTechnician(Long technicianId) {
        return timeLogRepository.findByTechnicianId(technicianId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    private TimeLogResponse mapToResponse(TimeLog timeLog){
        WorkOrder workOrder = timeLog.getWorkOrder();
        UserAuth technician = timeLog.getTechnician();

        return new TimeLogResponse(
                timeLog.getId(),
                workOrder.getId(),
                workOrder.getTitle(),
                technician.getId(),
                technician.getUserName(),
                timeLog.getStartTime(),
                timeLog.getEndTime(),
                timeLog.getDescription(),
                timeLog.getCreatedAt()
        );
    }
}
