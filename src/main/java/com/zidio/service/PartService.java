package com.zidio.service;

import com.zidio.dto.request.PartRequest;
import com.zidio.entity.Part;

import java.util.List;

public interface PartService {
    Part createPart(PartRequest request);

    Part updatePart(Long id, PartRequest request);

    Part getPartById(Long id);

    List<Part> getAllParts();

    List<Part> getActiveParts();

    List<Part> searchParts(String partName);

    Part deletePart(Long id);

}
