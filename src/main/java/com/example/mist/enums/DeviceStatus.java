package com.example.mist.enums;

import lombok.Getter;

@Getter
public enum DeviceStatus {
    ACTIVE("АКТИВНЫЙ"),
    REVOKED("АННУЛИРОВАННЫЙ"),
    BLOCKED("ЗАБЛОКИРОВАННЫЙ");

    private final String name;
    DeviceStatus(String name) {
        this.name = name;
    }
}
