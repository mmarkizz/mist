package com.example.mist.Entity.capability;

import com.example.mist.enums.CapabilityTokenType;
import com.example.mist.enums.TargetType;
import com.example.mist.Entity.identity.BaseEntity;
import com.example.mist.Entity.identity.DeviceEntity;
import com.example.mist.Entity.identity.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(
        name = "capability_tokens",
        indexes = {
                @Index(name = "idx_ct_token_hash", columnList = "token_hash", unique = true),
                @Index(name = "idx_ct_expires_at", columnList = "expires_at")
        }
)
@Getter
@Setter
@NoArgsConstructor
public class CapabilityTokenEntity extends BaseEntity {

    @Column(name = "token_hash", nullable = false, unique = true, length = 512)
    private String tokenHash;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 64)
    private CapabilityTokenType type;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "issuer_user_id")
    private UserEntity issuerUser;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "issuer_device_id")
    private DeviceEntity issuerDevice;

    @Enumerated(EnumType.STRING)
    @Column(name = "target_type", nullable = false, length = 32)
    private TargetType targetType;

    @Column(name = "target_id")
    private UUID targetId;

    @Column(name = "payload_json", columnDefinition = "TEXT")
    private String payloadJson;

    @Column(name = "max_uses", nullable = false)
    private Integer maxUses = 1;

    @Column(name = "used_count", nullable = false)
    private Integer usedCount = 0;

    @Column(name = "expires_at", nullable = false)
    private Instant expiresAt;

    @Column(name = "revoked_at")
    private Instant revokedAt;
}
