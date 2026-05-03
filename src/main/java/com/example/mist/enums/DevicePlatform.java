package com.example.mist.enums;

import lombok.Getter;

@Getter
public enum DevicePlatform {

    IOS("АЙФОН"),
    MACOS("МАКБУК"),
    WINDOWS("ВИНДОВС"),
    ANDROID("АНДРОИД");

    private final String name;
    DevicePlatform(String name) {
        this.name = name;
    }
}
