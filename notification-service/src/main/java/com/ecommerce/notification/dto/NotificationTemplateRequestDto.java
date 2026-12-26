package com.ecommerce.notification.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class NotificationTemplateRequestDto {

    @NotBlank(message = "Template name is required")
    @Size(max = 150, message = "Template name must not exceed 150 characters")
    private String templateName;

    @NotBlank(message = "Template subject is required")
    @Size(max = 255, message = "Subject must not exceed 255 characters")
    private String subject;

    @NotBlank(message = "Template body is required")
    private String body;
}
