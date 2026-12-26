package com.ecommerce.notification.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationLogRequestDto {

    @NotNull(message = "Notification ID is required")
    @Positive(message = "Notification ID must be greater than zero")
    private Long notificationId;

    @NotBlank(message = "Notification channel is required")
    @Size(max = 50, message = "Channel must not exceed 50 characters")
    private String channel;
}
