package com.ecommerce.inventory.enums;

public enum StockReservationStatus {

    ACTIVE,       // Reservation is currently holding stock
    CONFIRMED,    // Reservation has been fulfilled by an order
    RELEASED,     // Reservation has been released
    EXPIRED,      // Reservation has expired
    CANCELLED     // Reservation was cancelled
}
