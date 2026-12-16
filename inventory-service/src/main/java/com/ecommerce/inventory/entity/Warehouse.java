package com.ecommerce.inventory.entity;

import com.ecommerce.inventory.enums.WarehouseStatus;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "warehouses",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_warehouse_name",
                        columnNames = "name"
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class Warehouse {
    // id, name, address, status
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false, length = 150)
    private String name;

    @Column(name = "address", nullable = false, length = 500)
    private String address;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 20)
    private WarehouseStatus status;

    @PrePersist
    protected void onCreate() {
        if (status == null) {
            status = WarehouseStatus.ACTIVE;
        }
    }
}
