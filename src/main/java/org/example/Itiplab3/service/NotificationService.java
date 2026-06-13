package org.example.Itiplab3.service;

import org.example.Itiplab3.dto.NotificationCreateDto;
import org.example.Itiplab3.entity.Notification;
import org.example.Itiplab3.entity.NotificationChannel;
import org.example.Itiplab3.entity.NotificationStatus;
import org.example.Itiplab3.entity.User;
import org.example.Itiplab3.repository.NotificationRepository;
import org.example.Itiplab3.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class NotificationService {
    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public NotificationService(NotificationRepository notificationRepository, UserRepository userRepository) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public Notification createNotification(String title, String message, NotificationChannel channel, Long recipientId) {
        User user = userRepository.findById(recipientId)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + recipientId));

        Notification notification = new Notification();
        notification.setTitle(title);
        notification.setMessage(message);
        notification.setChannel(channel);
        notification.setStatus(NotificationStatus.CREATED);
        notification.setRecipient(user);

        return notificationRepository.save(notification);
    }

    @Transactional
    public void createNotificationWithBug(String title, Long recipientId) {
        createNotification(title, "Test", NotificationChannel.EMAIL, recipientId);
        throw new RuntimeException("Ошибка транзакции уведомления!");
    }

    public List<Notification> getNotificationsByRecipient(Long recipientId) {
        return notificationRepository.findByRecipientId(recipientId);
    }

    public List<Notification> getAllNotifications() {
        return notificationRepository.findAll();
    }

    public Notification getNotificationById(Long id) {
        return notificationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found with id: " + id));
    }

    public List<Notification> getNotificationsByStatus(NotificationStatus status) {
        return notificationRepository.findByStatus(status);
    }

    public List<Notification> getNotificationsByChannel(NotificationChannel channel) {
        return notificationRepository.findByChannel(channel);
    }

    @Transactional
    public Notification updateNotification(Long id, NotificationCreateDto dto) {
        Notification notification = getNotificationById(id);

        User recipient = userRepository.findById(dto.getRecipientId())
                .orElseThrow(() -> new RuntimeException("User not found with id: " + dto.getRecipientId()));

        notification.setTitle(dto.getTitle());
        notification.setMessage(dto.getMessage());
        notification.setChannel(org.example.Itiplab3.entity.NotificationChannel.valueOf(dto.getChannel()));
        notification.setRecipient(recipient);

        return notificationRepository.save(notification);
    }

    @Transactional
    public void deleteNotification(Long id) {
        Notification notification = getNotificationById(id);
        notificationRepository.delete(notification);
    }

    public List<Notification> getByStatus(NotificationStatus status) {
        return notificationRepository.findByStatus(status);
    }

    public List<Notification> getByChannel(NotificationChannel channel) {
        return notificationRepository.findByChannel(channel);
    }
}