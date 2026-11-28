package com.zidio.controller;

import com.zidio.dto.ApiResponse;
import com.zidio.dto.request.PartUsageRequest;
import com.zidio.dto.response.PartUsageResponse;
import com.zidio.service.PartUsageService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/part-usage")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class PartUsageController {
    private final PartUsageService partUsageService;
    @PostMapping("/use")
    @PreAuthorize("hasAuthority('USE_PARTS')")
    public ResponseEntity<ApiResponse<PartUsageResponse>> usagePart(@Valid @RequestBody PartUsageRequest request) {

        PartUsageResponse partUsage = partUsageService.usePart(request);
        ApiResponse<PartUsageResponse> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                "Part used successfully",
                partUsage,
                OffsetDateTime.now()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping("/work-order/{workOrderId}")
    @PreAuthorize("hasAuthority('VIEW_PARTS')")
    public ResponseEntity<ApiResponse<List<PartUsageResponse>>> getByPartOrder(@PathVariable Long workOrderId) {

        List<PartUsageResponse> partUsages = partUsageService.getByWorkOrder(workOrderId);
        ApiResponse<List<PartUsageResponse>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Part usage fetched successfully",
                partUsages,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }
    @GetMapping("/part/{partId}")
    @PreAuthorize("hasAuthority('VIEW_PARTS')")
    public ResponseEntity<ApiResponse<List<PartUsageResponse>>> getByPart(@PathVariable Long partId) {

        List<PartUsageResponse> partUsages = partUsageService.getByPart(partId);
        ApiResponse<List<PartUsageResponse>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Part usage fetched successfully",
                partUsages,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }
}