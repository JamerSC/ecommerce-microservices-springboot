package com.ecommerce.order.entity;

public class OrderItem {
    // id, order_id, product_id, product_name, sku, unit_price, quantity, line_total
    
    // Design decision: Store product name, SKU, and price snapshots in order_items.
    // This preserves the purchase details even if the product's name or price changes later.
}
