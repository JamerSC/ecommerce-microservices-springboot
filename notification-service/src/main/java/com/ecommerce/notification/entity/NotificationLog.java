package com.ecommerce.notification.entity;

import com.ecommerce.notification.enums.NotificationStatus;
import jakarta.persistence.*;
import lombok.*;

import java.time.OffsetDateTime;

@Entity
@Table(name = "notification_logs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class NotificationLog {
    //id, notification_id, channel, sent_at, delivery_status

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "notification_id", nullable = false)
    private Long notificationId; // user id

    @Column(name = "channel", nullable = false)
    private String channel;

    @Column(name = "sent_at", nullable = false)
    private OffsetDateTime sentAt;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false, length = 30)
    private NotificationStatus status;
}
