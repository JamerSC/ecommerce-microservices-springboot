package com.ecommerce.notification.dto;

import com.ecommerce.notification.enums.NotificationStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationLogResponseDto {

    private String id;

    private String notificationId;

    private String channel;

    private OffsetDateTime sentAt;

    private NotificationStatus status;
}
