package com.zidio.service.impl;

import com.zidio.dto.request.PartRequest;
import com.zidio.entity.Part;
import com.zidio.exception.PartNotFoundException;
import com.zidio.repository.PartRepository;
import com.zidio.service.PartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class PartServiceImpl implements PartService {

    private final PartRepository partRepository;

    @Override
    public Part createPart(PartRequest request) {

        if (partRepository.findByPartNumber(request.getPartNumber()).isPresent()) {
            throw new RuntimeException("Part already exists with Part Number : " + request.getPartNumber());}

        Part part = new Part();

        part.setPartName(request.getPartName());
        part.setPartNumber(request.getPartNumber());
        part.setDescription(request.getDescription());
        part.setPrice(request.getPrice());
        part.setStockQuantity(request.getStockQuantity());

        // New part is active by default
        if (request.getActive() != null) {
            part.setActive(request.getActive());
        } else {
            part.setActive(true);
        }

        OffsetDateTime now = OffsetDateTime.now();

        part.setCreatedAt(now);
        part.setUpdatedAt(now);

        return partRepository.save(part);
    }

    @Override
    public Part updatePart(Long id, PartRequest request) {

        Part existingPart = partRepository.findById(id)
                .orElseThrow(() -> new PartNotFoundException("Part Not Found with ID : " + id));

        partRepository.findByPartNumber(request.getPartNumber())
                .filter(part -> !part.getId().equals(id))
                .ifPresent(part -> {throw new RuntimeException("Part already exists with Part Number : " + request.getPartNumber());});

        existingPart.setPartName(request.getPartName());
        existingPart.setPartNumber(request.getPartNumber());
        existingPart.setDescription(request.getDescription());
        existingPart.setPrice(request.getPrice());
        existingPart.setStockQuantity(request.getStockQuantity());

        if (request.getActive() != null) {
            existingPart.setActive(request.getActive());
        }

        existingPart.setUpdatedAt(OffsetDateTime.now());

        return partRepository.save(existingPart);
    }

    @Override
    @Transactional(readOnly = true)
    public Part getPartById(Long id) {

        return partRepository.findById(id).orElseThrow(() -> new PartNotFoundException("Part Not Found with ID : " + id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<Part> getAllParts() {
        return partRepository.findAll();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Part> getActiveParts() {

        return partRepository.findByActiveTrue();
    }

    @Override
    @Transactional(readOnly = true)
    public List<Part> searchParts(String partName) {

        return partRepository.findByPartNameContainingIgnoreCase(partName);
    }

    @Override
    public Part deletePart(Long id) {

        Part existingPart = partRepository.findById(id)
                .orElseThrow(() -> new PartNotFoundException("Part Not Found with ID : " + id));

        existingPart.setActive(false);
        existingPart.setUpdatedAt(OffsetDateTime.now());

        return partRepository.save(existingPart);
    }
}