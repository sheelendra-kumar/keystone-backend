package com.zidio.service;

import com.zidio.dto.request.PartUsageRequest;
import com.zidio.dto.response.PartUsageResponse;

import java.util.List;

public interface PartUsageService {
    PartUsageResponse usePart(PartUsageRequest request);

    List<PartUsageResponse> getByWorkOrder(Long workOrderId);

    List<PartUsageResponse> getByPart(Long partId);
}
