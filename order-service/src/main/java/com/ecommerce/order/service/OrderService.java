package com.ecommerce.order.service;

import com.ecommerce.order.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDate;
import java.util.List;

public interface OrderService {


    Page<OrderDto> getAllOrders(
            String search,
            LocalDate dateFrom,
            LocalDate dateTo,
            Pageable pageable
    );

    List<OrderDto> getAllMockOrders();

    OrderDto getOrderById(Long orderId);

    OrderDto createOrder(CreateOrderDto orderDto);

    OrderDto updateOrder(Long orderId, UpdateOrderDto orderDto);

    void deleteOrder(Long orderId);

    // ==========================================
    // CUSTOMER
    // ==========================================

    OrderResponseDto createMyOrder(Long customerId, OrderRequestDto dto);

    List<OrderDto> getMyOrders(Long customerId);
}
