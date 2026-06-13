package org.example.Itiplab3.repository;

import org.example.Itiplab3.entity.Notification;
import org.example.Itiplab3.entity.NotificationChannel;
import org.example.Itiplab3.entity.NotificationStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface NotificationRepository extends JpaRepository<Notification, Long> {
    List<Notification> findByStatus(NotificationStatus status);
    List<Notification> findByChannel(NotificationChannel channel);
    List<Notification> findByRecipientId(Long recipientId);
}

