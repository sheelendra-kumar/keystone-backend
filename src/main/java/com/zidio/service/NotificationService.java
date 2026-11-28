package com.zidio.service;

import com.zidio.dto.request.NotificationRequest;
import com.zidio.dto.response.NotificationResponse;
import java.util.List;
public interface NotificationService {
    NotificationResponse createNotification(NotificationRequest request);
    NotificationResponse getNotificationById(Long id);
    List<NotificationResponse> getNotificationByUser(Long userId);
    List<NotificationResponse> getUnreadNotification(Long userId);
    long getUnreadNotificationCount(Long userId);
    NotificationResponse markAsRead(Long id);
    void deleteNotification(Long id);

}
