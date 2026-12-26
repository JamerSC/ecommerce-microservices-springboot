package com.ecommerce.notification.dto;

import com.ecommerce.notification.enums.NotificationStatus;
import com.ecommerce.notification.enums.NotificationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationResponseDto {

    private String id;

    private Long customerId;

    private String title;

    private String message;

    private NotificationType type;

    private NotificationStatus status;
}
