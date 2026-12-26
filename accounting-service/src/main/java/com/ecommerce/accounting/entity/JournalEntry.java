package com.ecommerce.accounting.entity;

import com.ecommerce.accounting.enums.JournalEntryStatus;
import jakarta.persistence.*;
import lombok.*;
import org.springframework.data.annotation.CreatedBy;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedBy;
import org.springframework.data.annotation.LastModifiedDate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "journal_entries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "lines")
public class JournalEntry {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String journalNumber;

    @Column(nullable = false)
    private LocalDate transactionDate;

    @Column(length = 255)
    private String description;

    // Source service: PURCHASE, PAYMENT, ORDER, etc.
    @Column(nullable = false, length = 50)
    private String sourceService;

    // Reference ID from the originating microservice
    private Long referenceId;

    @Column(length = 100)
    private String referenceNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 30)
    private JournalEntryStatus status;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal totalDebit = BigDecimal.ZERO;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal totalCredit = BigDecimal.ZERO;

    @Column(length = 3)
    private String currency = "USD";

    @OneToMany(
            mappedBy = "journalEntry",
            cascade = CascadeType.ALL,
            orphanRemoval = true
    )
    private List<JournalEntryLine> lines = new ArrayList<>();

//    @CreatedBy
    @Column(name = "posted_by", nullable = false, updatable = false)
    private Long postedBy;

//    @CreatedDate
    @Column(name = "posted_at", nullable = false, updatable = false)
    private OffsetDateTime postedAt;

    @CreatedBy
    @Column(name = "created_by", nullable = false, updatable = false)
    private Long createdBy;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

//    @LastModifiedBy
//    @Column(name = "updated_by", nullable = false)
//    private Long updatedBy;
//
//    @LastModifiedDate
//    @Column(name = "updated_at", nullable = false)
//    private OffsetDateTime updatedAt;
}
