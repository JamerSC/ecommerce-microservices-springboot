package com.ecommerce.inventory.enums;

public enum StockMovementType {
    PURCHASE,       // Stock received from supplier
    SALE,           // Stock deducted from a sale
    RESERVATION,    // Stock reserved for an order
    RELEASE,        // Previously reserved stock released
    RETURN,         // Stock returned by customer
    ADJUSTMENT,     // Manual stock correction
    TRANSFER_IN,    // Stock transferred into warehouse
    TRANSFER_OUT,   // Stock transferred out of warehouse
    DAMAGE,         // Damaged stock
    RESTOCK         // Returned or replenished stock
}
