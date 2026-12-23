package com.ecommerce.payment.entity;

import com.ecommerce.payment.enums.PaymentStatus;
<<<<<<< Updated upstream
=======
import com.ecommerce.payment.enums.RefundStatus;
>>>>>>> Stashed changes
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "refunds")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
public class Refund {

    // id, payment_id, amount, reason, status

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "payment_id", nullable = false)
    private Long paymentId;

    @Column(name = "total_amount",
            nullable = false, precision = 12, scale = 2)
    private BigDecimal totalAmount;

    @Column(name = "reason", columnDefinition = "TEXT")
    private String reason;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
<<<<<<< Updated upstream
    private PaymentStatus status;
=======
    private RefundStatus status;
>>>>>>> Stashed changes
}
