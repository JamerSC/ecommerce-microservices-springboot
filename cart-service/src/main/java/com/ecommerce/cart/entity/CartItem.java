package com.ecommerce.cart.entity;

import com.ecommerce.cart.enums.CartStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.OffsetDateTime;

@Entity
@Table(name = "cart_items")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class CartItem {
    //id, cart_id, product_id, quantity, added_at

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cart_id", nullable = false)
    private Long cartId;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @CreatedDate
    @Column(name = "added_at", nullable = false, updatable = false)
    private OffsetDateTime addedAt;

//    @CreatedBy
//    @Column(name = "created_by", nullable = false, updatable = false)
//    private Long createdBy;
//
//    @CreatedDate
//    @Column(name = "created_at", nullable = false, updatable = false)
//    private OffsetDateTime createdAt;
//
//    @LastModifiedBy
//    @Column(name = "updated_by", nullable = false)
//    private Long updatedBy;
//
//    @LastModifiedDate
//    @Column(name = "updated_at", nullable = false)
//    private OffsetDateTime updatedAt;
}
