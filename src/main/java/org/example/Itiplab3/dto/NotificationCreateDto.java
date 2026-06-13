package org.example.Itiplab3.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class NotificationCreateDto {
    @NotBlank(message = "Заголовок не может быть пустым")
    private String title;

    @NotBlank(message = "Сообщение не может быть пустым")
    private String message;

    @NotBlank(message = "Канал связи обязателен")
    private String channel;

    @NotNull(message = "ID получателя обязателен")
    private Long recipientId;
}

