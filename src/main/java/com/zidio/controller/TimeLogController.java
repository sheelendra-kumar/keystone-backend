package com.zidio.controller;

import com.zidio.dto.ApiResponse;
import com.zidio.dto.request.TimeLogRequest;
import com.zidio.dto.response.TimeLogResponse;
import com.zidio.service.TimeLogService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.time.OffsetDateTime;
import java.util.List;

import static com.zidio.constants.ApplicationConstants.*;

@RestController
@RequestMapping("/api/time-log")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class TimeLogController {
    private final TimeLogService timeLogService;
@PostMapping
@PreAuthorize("hasAuthority('ADD_TIME_LOGS')")
    public ResponseEntity<ApiResponse<TimeLogResponse>> createTimeLog(@Valid @RequestBody TimeLogRequest request){
        TimeLogResponse timeLog = timeLogService.createTimeLog(request);

        ApiResponse<TimeLogResponse> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                TIME_LOG_CREATED,
                timeLog,
                OffsetDateTime.now()
        );
                return  ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(response);
    }
@GetMapping("/{id}")
@PreAuthorize("hasAuthority('VIEW_TIME_LOGS')")
   public ResponseEntity<ApiResponse<TimeLogResponse>> getTimeLogById(@PathVariable Long id){
      TimeLogResponse timeLog = timeLogService.getTimeLogById(id);

          ApiResponse<TimeLogResponse> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                  TIME_LONG_FETCHED,
                timeLog,
                OffsetDateTime.now()
          );
          return ResponseEntity.ok(response);
  }
@GetMapping("/work-order/{workOrderId}")
@PreAuthorize("hasAuthority('VIEW_TIME_LOGS')")
  public ResponseEntity<ApiResponse<List<TimeLogResponse>>> getByWorkOrder(@PathVariable Long workOrderId){
     List<TimeLogResponse> timeLog = timeLogService.getByWorkOrder(workOrderId);

     ApiResponse<List<TimeLogResponse>> response = new ApiResponse<>(
             true,
             HttpStatus.OK.value(),
             TIME_LONG_FETCHED,
             timeLog,
             OffsetDateTime.now()
     );
     return ResponseEntity.ok(response);
    }
@GetMapping("/technician/{technicianId}")
@PreAuthorize("hasAuthority('VIEW_TIME_LOGS')")
   public ResponseEntity<ApiResponse<List<TimeLogResponse>>> getByTechnicianId(@PathVariable Long technicianId){
       List<TimeLogResponse> timeLogs = timeLogService.getByTechnician(technicianId);

       ApiResponse<List<TimeLogResponse>> response = new ApiResponse<>(
              true,
              HttpStatus.OK.value(),
               TIME_LONG_FETCHED,
              timeLogs,
              OffsetDateTime.now()
       );
       return ResponseEntity.ok(response);
  }
}
