package com.example.mist.Entity.identity;

import com.example.mist.enums.DevicePlatform;
import com.example.mist.enums.DeviceStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Entity
@Table(name = "devices")
@Setter
@Getter
@NoArgsConstructor
public class DeviceEntity extends BaseEntity{

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false)
    private UserEntity user;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 16)
    private DevicePlatform platform;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 32)
    private DeviceStatus status = DeviceStatus.ACTIVE;

    @Column(name = "device_name", nullable = false, length = 128)
    private String deviceName;

    @Column(name = "device_public_key", nullable = false, unique = true, length = 512)
    private String devicePublicKey;

    @Column(name = "last_seen_at")
    private Instant lastSeenAt;
}
