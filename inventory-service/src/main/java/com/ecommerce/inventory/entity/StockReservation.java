package com.ecommerce.inventory.entity;

import com.ecommerce.inventory.enums.StockReservationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
//@Table(name = "stock_reservations")
@Table(
        name = "stock_reservations",
        indexes = {
                @Index(
                        name = "idx_reservation_order",
                        columnList = "order_id"
                ),
                @Index(
                        name = "idx_reservation_product",
                        columnList = "product_id"
                ),
                @Index(
                        name = "idx_reservation_status_expiry",
                        columnList = "status, expires_at"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class StockReservation {
    // id, order_id, product_id, quantity, status, expires_at


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "product_id", nullable = false)
    private Long productId;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private StockReservationStatus status;

    @Column(name = "expires_at", nullable = false, updatable = false)
    private OffsetDateTime expiresAt;

    @PrePersist
    protected void onCreate() {

        if (status == null) {
            status = StockReservationStatus.ACTIVE;
        }

        if (expiresAt == null) {
            expiresAt = OffsetDateTime.now().plusMinutes(15);
        }

//        Note: The 15-minute expiration is an example policy.
//        You can configure this duration through application properties later.
    }

    @CreatedBy
    @Column(name = "created_by", nullable = false, updatable = false)
    private Long createdBy;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;;

    @LastModifiedBy
    @Column(name = "updated_by", nullable = false)
    private Long updatedBy;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}
