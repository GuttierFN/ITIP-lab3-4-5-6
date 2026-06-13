package org.example.Itiplab3.controller;

import jakarta.validation.Valid;
import org.example.Itiplab3.dto.NotificationCreateDto;
import org.example.Itiplab3.dto.NotificationResponseDto;
import org.example.Itiplab3.entity.Notification;
import org.example.Itiplab3.entity.NotificationChannel;
import org.example.Itiplab3.entity.NotificationStatus;
import org.example.Itiplab3.service.NotificationService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @PostMapping("/send")
    @ResponseStatus(HttpStatus.CREATED)
    public NotificationResponseDto createNotification(@Valid @RequestBody NotificationCreateDto dto) {
        Notification notification = notificationService.createNotification(
                dto.getTitle(),
                dto.getMessage(),
                NotificationChannel.valueOf(dto.getChannel().toUpperCase()),
                dto.getRecipientId()
        );
        return convertToDto(notification);
    }

    @PostMapping("/test-bug")
    public void testBug(@RequestParam String title, @RequestParam Long userId) {
        notificationService.createNotificationWithBug(title, userId);
    }

    @GetMapping("/all")
    public List<NotificationResponseDto> getAllNotifications() {
        return notificationService.getAllNotifications()
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    @GetMapping("/{id}")
    public NotificationResponseDto getById(@PathVariable Long id) {
        return convertToDto(notificationService.getNotificationById(id));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        notificationService.deleteNotification(id);
    }

    @GetMapping("/status/{status}")
    public List<NotificationResponseDto> getByStatus(@PathVariable String status) {
        return notificationService.getNotificationsByStatus(
                        org.example.Itiplab3.entity.NotificationStatus.valueOf(status.toUpperCase())
                ).stream()
                .map(this::convertToDto)
                .toList();
    }

    @GetMapping("/channel/{channel}")
    public List<NotificationResponseDto> getByChannel(@PathVariable String channel) {
        return notificationService.getNotificationsByChannel(
                        org.example.Itiplab3.entity.NotificationChannel.valueOf(channel.toUpperCase())
                ).stream()
                .map(this::convertToDto)
                .toList();
    }

    @PutMapping("/{id}")
    public NotificationResponseDto updateNotification(@PathVariable Long id, @Valid @RequestBody NotificationCreateDto dto) {
        Notification updated = notificationService.updateNotification(id, dto);
        return convertToDto(updated);
    }

    private NotificationResponseDto convertToDto(Notification notification) {
        NotificationResponseDto dto = new NotificationResponseDto();
        dto.setId(notification.getId());
        dto.setTitle(notification.getTitle());
        dto.setMessage(notification.getMessage());
        dto.setChannel(notification.getChannel().name());
        dto.setStatus(notification.getStatus().name());
        if (notification.getRecipient() != null) {
            dto.setRecipientId(notification.getRecipient().getId());
        }
        return dto;
    }
}

