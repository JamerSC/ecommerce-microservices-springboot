package com.ecommerce.order.dto;

import lombok.*;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderStatusHistoryResponseDto {
    private String id;

    private String previousStatus;

    private String newStatus;

    private String changedBy;

    private OffsetDateTime changedAt;
}
