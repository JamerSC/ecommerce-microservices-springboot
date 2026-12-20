package com.ecommerce.payment.entity;

import com.ecommerce.payment.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(name = "payments")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Payment {

    // Use a payment provider such as Stripe or PayPal rather than storing card numbers or CVV values in your database.
    
    // id, order_id, customer_id, amount, currency, status, provider

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    @Column(name = "total_amount",
            nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "currency", nullable = false, length = 30)
    private String currency;

    @Column(name = "provider", nullable = false, length = 30)
    private String provider;

    @Column(name = "card_number", nullable = false, length = 30)
    private String cardNumber;

    @Column(name = "ccv", nullable = false, length = 5)
    private String ccv;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PaymentStatus status;

    @CreatedBy
    @Column(name = "paid_by", nullable = false, updatable = false)
    private Long paidBy;

    @CreatedDate
    @Column(name = "payment_at", nullable = false, updatable = false)
    private OffsetDateTime paymentAt;;

    @LastModifiedBy
    @Column(name = "updated_by", nullable = false)
    private Long updatedBy;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;;
}
