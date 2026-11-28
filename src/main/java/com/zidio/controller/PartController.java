package com.zidio.controller;

import com.zidio.dto.ApiResponse;
import com.zidio.dto.request.PartRequest;
import com.zidio.entity.Part;
import com.zidio.service.PartService;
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
@RequestMapping("/api/parts")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class PartController {

    private final PartService partService;

    @PostMapping("/create")
    @PreAuthorize("hasAuthority('ADD_PARTS')")
    public ResponseEntity<ApiResponse<Part>> createPart(@Valid @RequestBody PartRequest request) {

        Part part = partService.createPart(request);
        ApiResponse<Part> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                "Part created successfully",
                part,
                OffsetDateTime.now()
        );
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAuthority('UPDATE_PARTS')")
    public ResponseEntity<ApiResponse<Part>> updatePart(@PathVariable Long id, @Valid @RequestBody PartRequest request) {

        Part part = partService.updatePart(id, request);
        ApiResponse<Part> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Part updated successfully",
                part,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasAuthority('VIEW_PARTS')")
    public ResponseEntity<ApiResponse<Part>> getPartById(@PathVariable Long id) {

        Part part = partService.getPartById(id);
        ApiResponse<Part> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Part fetched successfully",
                part,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/getAllParts")
    @PreAuthorize("hasAuthority('VIEW_PARTS')")
    public ResponseEntity<ApiResponse<List<Part>>> getAllParts() {

        List<Part> parts = partService.getAllParts();
        ApiResponse<List<Part>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Parts fetched successfully",
                parts,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/active")
    @PreAuthorize("hasAuthority('VIEW_PARTS')")
    public ResponseEntity<ApiResponse<List<Part>>> getActiveParts() {

        List<Part> parts = partService.getActiveParts();
        ApiResponse<List<Part>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Active parts fetched successfully",
                parts,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @GetMapping("/search")
    @PreAuthorize("hasAuthority('VIEW_PARTS')")
    public ResponseEntity<ApiResponse<List<Part>>> searchParts(@RequestParam String name) {

        List<Part> parts = partService.searchParts(name);
        ApiResponse<List<Part>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Parts searched successfully",
                parts,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAuthority('DELETE_PARTS')")
    public ResponseEntity<ApiResponse<Part>> deletePart(@PathVariable Long id) {

        Part part = partService.deletePart(id);
        ApiResponse<Part> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                "Part deleted successfully",
                part,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }
}