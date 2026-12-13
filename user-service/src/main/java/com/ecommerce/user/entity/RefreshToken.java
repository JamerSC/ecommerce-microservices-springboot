package com.ecommerce.user.entity;

import lombok.*;

import java.time.OffsetDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class RefreshToken {
    // id, user_id, token_hash, expires_at, revoked

    private Long id;
    private Long userId;
    private String tokenHash;
    private OffsetDateTime expiresAt;
    private Boolean revoked;
}
