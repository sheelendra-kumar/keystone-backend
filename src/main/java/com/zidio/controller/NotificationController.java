package com.zidio.controller;

import com.zidio.constants.NotificationConstants;
import com.zidio.dto.ApiResponse;
import com.zidio.dto.request.NotificationRequest;
import com.zidio.dto.response.NotificationResponse;
import com.zidio.service.NotificationService;
import org.springframework.web.bind.annotation.RequestBody;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;

import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/notification")
@RequiredArgsConstructor
@SecurityRequirement(name = "bearerAuth")
public class NotificationController {
    private final NotificationService notificationService;
    @PostMapping("/create")
    public ResponseEntity<ApiResponse<NotificationResponse>> createNotification(@Valid @RequestBody NotificationRequest request){
        NotificationResponse notification = notificationService.createNotification(request);
        ApiResponse<NotificationResponse> response = new ApiResponse<>(
                true,
                HttpStatus.CREATED.value(),
                NotificationConstants.NOTIFICATION_CREATED,
                notification,
                OffsetDateTime.now()
        );
                return ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body(response);
    }
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<NotificationResponse>> getNotificationById(@PathVariable Long id){
        NotificationResponse notification = notificationService.getNotificationById(id);

        ApiResponse<NotificationResponse> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                NotificationConstants.NOTIFICATION_FETCHED,
                notification,
                OffsetDateTime.now()
        );
        return ResponseEntity
                .status(HttpStatus.OK.value())
                .body(response);
    }

    @GetMapping("/user{userId}")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> getNotificationByUser(@PathVariable Long userId){
        List<NotificationResponse> notifications = notificationService.getNotificationByUser(userId);
        ApiResponse<List<NotificationResponse>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                NotificationConstants.NOTIFICATION_FETCHED,
                notifications,
                OffsetDateTime.now()
        );
        return ResponseEntity
                .status(HttpStatus.OK.value())
                .body(response);
    }

    @GetMapping("/user{userId}/unread")
    public ResponseEntity<ApiResponse<List<NotificationResponse>>> GetUnreadNotification(@PathVariable Long userId){
        List<NotificationResponse> notification = notificationService.getUnreadNotification(userId);
        ApiResponse<List<NotificationResponse>> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                NotificationConstants.UNREAD_NOTIFICATION_FETCHED,
                notification,
                OffsetDateTime.now()
        );
        return ResponseEntity
                .status(HttpStatus.OK.value())
                .body(response);
    }

    @GetMapping("/user{userId}/count")
    public ResponseEntity<ApiResponse<Long>> getUnreadNotificationCount(@PathVariable Long userId){
        long unreadCount = notificationService.getUnreadNotificationCount(userId);
        ApiResponse<Long> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                NotificationConstants.UNREAD_NOTIFICATION_COUNT,
                unreadCount,
                OffsetDateTime.now()
        );
        return ResponseEntity
                .status(HttpStatus.OK.value())
                .body(response);
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<ApiResponse<NotificationResponse>> markAsRead(@PathVariable Long id){
        NotificationResponse notification = notificationService.markAsRead(id);
        ApiResponse<NotificationResponse> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                NotificationConstants.MARK_NOTIFICATION,
                notification,
                OffsetDateTime.now()
        );
        return ResponseEntity
                .status(HttpStatus.OK.value())
                .body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteNotification(@PathVariable Long id){
        notificationService.deleteNotification(id);
        ApiResponse<Void> response = new ApiResponse<>(
                true,
                HttpStatus.OK.value(),
                NotificationConstants.DELETE_NOTIFICATION,
                null,
                OffsetDateTime.now()
        );
        return ResponseEntity.ok(response);
    }
}
