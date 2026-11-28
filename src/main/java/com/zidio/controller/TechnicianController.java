package com.zidio.controller;

import com.zidio.constants.ApplicationConstants;
import com.zidio.dto.ApiResponse;
import com.zidio.entity.Technician;
import com.zidio.service.TechnicianService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/technician")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class TechnicianController {
    private final TechnicianService technicianService;
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<Technician>> createTechnician(@Valid @RequestBody Technician technician) {
        Technician created = technicianService.createTechnician(technician);

        ApiResponse<Technician> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                ApplicationConstants.TECHNICIAN_CREATED,
                created,
                OffsetDateTime.now()
        );

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Technician>> getTechnicianById(@PathVariable Long id) {
        Technician technician = technicianService.getTechnicianById(id);

        ApiResponse<Technician> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                ApplicationConstants.TECHNICIAN_FETCHED,
                technician,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }
    @GetMapping("/getAll")
    public ResponseEntity<ApiResponse<List<Technician>>> getAllTechnicians() {
        List<Technician> technicians = technicianService.AllTechnician();

        ApiResponse<List<Technician>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                ApplicationConstants.ALL_TECHNICIAN_FETCHED,
                technicians,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }
    @PutMapping("update/{id}")
    public ResponseEntity<ApiResponse<Technician>> updateTechnician(@PathVariable Long id, @Valid @RequestBody Technician technician) {
        Technician updated = technicianService.updateTechnician(id, technician);

        ApiResponse<Technician> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                ApplicationConstants.TECHNICIAN_UPDATED,
                updated,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }
    @DeleteMapping("delete/{id}")
    public ResponseEntity<ApiResponse<Technician>> deleteTechnician(@PathVariable Long id) {
        Technician deleted = technicianService.deleteTechnician(id);

        ApiResponse<Technician> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
               ApplicationConstants.TECHNICIAN_DELETED,
                deleted,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }
}
