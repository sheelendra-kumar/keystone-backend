package com.zidio.service;

import com.zidio.dto.request.TimeLogRequest;
import com.zidio.dto.response.TimeLogResponse;

import java.util.List;

public interface TimeLogService {

    TimeLogResponse createTimeLog(TimeLogRequest request);

    TimeLogResponse getTimeLogById(Long id);

    List<TimeLogResponse> getByWorkOrder(Long workOrderId);

    List<TimeLogResponse> getByTechnician(Long technicianId);


}
