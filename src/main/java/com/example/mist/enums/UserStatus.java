package com.example.mist.enums;

import lombok.Getter;

@Getter
public enum UserStatus {

    ACTIVE("Активный"),
    BLOCKED("Заблокированный");

    private final String name;
    UserStatus(String name) {
        this.name = name;
    }

}
