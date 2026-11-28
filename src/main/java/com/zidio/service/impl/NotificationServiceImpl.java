package com.zidio.service.impl;

import com.zidio.dto.request.NotificationRequest;
import com.zidio.dto.response.NotificationResponse;
import com.zidio.entity.Notification;
import com.zidio.exception.NotificationNotFoundException;
import com.zidio.exception.RecipientNotFoundException;
import com.zidio.repository.NotificationRepository;
import com.zidio.repository.UserAuthRepository;
import com.zidio.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class NotificationServiceImpl implements NotificationService {
    private final NotificationRepository notificationRepository;
    private final UserAuthRepository userAuthRepository;
    @Override
    public NotificationResponse createNotification(NotificationRequest request) {
        if(!userAuthRepository.existsById(request.getRecipientId())){
            throw new RecipientNotFoundException("Recipient not found with ID : "+request.getRecipientId());
        }
        Notification notification = new Notification();
        notification.setRecipientId(request.getRecipientId());
        notification.setTitle(request.getTitle());
        notification.setMessage(request.getMessage());
        notification.setType(request.getType());
        notification.setIsRead(false);
        notification.setCreatedAt(OffsetDateTime.now());

        Notification saveNotification = notificationRepository.save(notification);

        return mapToResponse(saveNotification);
    }

    @Override
    @Transactional(readOnly = true)
    public NotificationResponse getNotificationById(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(()-> new NotificationNotFoundException( "Notification not found with ID : " + id));

        return mapToResponse(notification);
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getNotificationByUser(Long userId) {
        validateRecipient(userId);
        return notificationRepository
                .findByRecipientIdOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<NotificationResponse> getUnreadNotification(Long userId) {
        validateRecipient(userId);
        return notificationRepository
                .findByRecipientIdAndIsReadFalseOrderByCreatedAtDesc(userId)
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public long getUnreadNotificationCount(Long userId) {
        validateRecipient(userId);
        return notificationRepository
                .countByRecipientIdAndIsReadFalse(userId);
    }

    @Override
    public NotificationResponse markAsRead(Long id) {
        Notification notification = notificationRepository.findById(id)
                .orElseThrow(()-> new NotificationNotFoundException("Notification Not found with ID : "+id));
       notification.setIsRead(true);
       Notification updateNotification = notificationRepository.save(notification);
        return mapToResponse(updateNotification);
    }

    @Override
    public void deleteNotification(Long id) {
     Notification notification = notificationRepository.findById(id)
             .orElseThrow(()-> new NotificationNotFoundException("Notification not found with ID : "+id));
        notificationRepository.delete(notification);

    }
    private NotificationResponse mapToResponse(Notification notification){
        return new NotificationResponse(
                notification.getId(),
                notification.getRecipientId(),
                notification.getTitle(),
                notification.getMessage(),
                notification.getType(),
                notification.getIsRead(),
                notification.getCreatedAt()
        );
    }
    private void validateRecipient(Long userId){
        if(!userAuthRepository.existsById(userId)){
            throw new RecipientNotFoundException("Recipient not found with ID : "+userId);
        }
    }


}
