package org.example.Itiplab3.dto;

import lombok.Getter;
import lombok.Setter;
import org.example.Itiplab3.entity.NotificationChannel;
import java.time.LocalDateTime;

@Getter
@Setter
public class NotificationResponseDto {
    private Long id;
    private String title;
    private String message;
    private String channel;
    private String status;
    private LocalDateTime createdAt;
    private Long recipientId;
}

