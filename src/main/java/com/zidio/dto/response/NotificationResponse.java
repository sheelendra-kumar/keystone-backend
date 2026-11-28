package com.zidio.dto.response;

import com.zidio.entity.enums.NotificationType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.OffsetDateTime;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class NotificationResponse {
    private Long id;
    private Long recipientId;
    private String title;
    private String message;
    private NotificationType type;
    private Boolean isRead;
    private OffsetDateTime createdAt;
}
