package com.ecommerce.notification.dto;

import com.ecommerce.notification.enums.NotificationType;
import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationRequestDto {

    @NotNull(message = "Customer ID is required")
    @Positive(message = "Customer ID must be greater than zero")
    private Long customerId;

    @NotBlank(message = "Notification title is required")
    @Size(max = 255, message = "Title must not exceed 255 characters")
    private String title;

    @NotBlank(message = "Notification message is required")
    private String message;

    @NotNull(message = "Notification type is required")
    private NotificationType type;
}
