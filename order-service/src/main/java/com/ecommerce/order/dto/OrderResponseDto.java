package com.ecommerce.order.dto;

import com.ecommerce.order.enums.OrderStatus;
import lombok.*;

import java.math.BigDecimal;
import java.time.OffsetDateTime;
import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class OrderResponseDto {
    private String id;

    private Long customerId;

    private BigDecimal totalAmount;

    private OrderStatus status;

    private List<OrderItemResponseDto> items;

    private String createdBy;

    private OffsetDateTime createdAt;

    private String updatedBy;

    private OffsetDateTime updatedAt;
}
