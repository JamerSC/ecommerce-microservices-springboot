package com.ecommerce.payment.entity;

import com.ecommerce.payment.enums.PaymentStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

@Entity
@Table(
        name = "payments",
        indexes = {
                @Index(name = "idx_payment_order_id", columnList = "order_id"),
                @Index(name = "idx_payment_customer_id", columnList = "customer_id"),
                @Index(name = "idx_payment_reference", columnList = "payment_reference")
        }
)
//@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Payment {

    // Use a payment provider such as Stripe or PayPal rather than storing card numbers or CVV values in your database.
    
    // id, order_id, customer_id, amount, currency, status, provider

<<<<<<< Updated upstream
=======
    // Card number - Do not store
    // CCV / CVV - Never store
    //Card last four digits - Allowed
    //Provider transaction ID - Recommended
    //Provider payment token - Use securely
    // Never store CVV, even encrypted. Prefer provider-hosted checkout or tokenized payment methods.

>>>>>>> Stashed changes
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

<<<<<<< Updated upstream
=======
    // Order and Customer references
>>>>>>> Stashed changes
    @Column(name = "order_id", nullable = false)
    private Long orderId;

    @Column(name = "customer_id", nullable = false)
    private Long customerId;

    // Payment information
    @Column(name = "total_amount", nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

<<<<<<< Updated upstream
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
=======
    @Column(name = "currency", nullable = false, length = 3)
    private String currency;
>>>>>>> Stashed changes

    @Column(name = "provider", nullable = false, length = 30)
    private String provider;

    // Payment provider information - Stripe PaymentIntent ID or PayPal transaction ID
    @Column(name = "payment_reference", length = 150)
    private String paymentReference;

    // CARD, PAYPAL, etc.
    @Column(name = "payment_method", length = 30)
    private String paymentMethod;

    // Only the last four digits may be stored - Last four digits only
    @Column(name = "card_last_four", length = 4)
    private String cardLastFour;

    // Payment status
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private PaymentStatus status;

    // Successful payment timestamp
    @Column(name = "payment_at")
    private OffsetDateTime paymentAt;

    // Auditing - User who initiated the payment
    @CreatedBy
    @Column(name = "paid_by", nullable = false, updatable = false)
    private Long paidBy;

    @CreatedDate
<<<<<<< Updated upstream
    @Column(name = "payment_at", nullable = false, updatable = false)
    private OffsetDateTime paymentAt;;
=======
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;
>>>>>>> Stashed changes

    @LastModifiedBy
    @Column(name = "updated_by", nullable = false)
    private Long updatedBy;

    @LastModifiedDate
    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;
}
