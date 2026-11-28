package com.zidio.entity;

import com.zidio.entity.enums.NotificationType;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name="notification")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="recipient_id", nullable = false)
    private Long recipientId;

    @Column(nullable = false, length=150)
    private String title;

    @Column(nullable = false, length=500)
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length=50)
    private NotificationType type;

    @Column(name = "is_read", nullable = false)
    private Boolean isRead;

    @Column(name="created_at", nullable = false)
    private OffsetDateTime createdAt;
}
