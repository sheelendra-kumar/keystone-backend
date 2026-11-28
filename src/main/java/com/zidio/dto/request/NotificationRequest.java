package com.zidio.dto.request;

import com.zidio.entity.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class NotificationRequest {

    @NotNull(message="recipient id is required")
    private Long recipientId;

    @NotBlank(message = "title is required")
    @Size(max=150, message = "Title must not exceed 150 characters")
    private String title;

    @NotBlank(message = "message is required")
    @Size(max=500, message = "Message must not exceed 500 characters")
    private String message;

    @NotNull(message = "type is required")
    private NotificationType type;
}
