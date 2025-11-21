package com.system.user.shared;


import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum EnumRole {

    ADMIN,
    USER;


    @JsonCreator
    public static EnumRole fromString(String value) {
        if (value == null) return null;
        return EnumRole.valueOf(value.toUpperCase());
    }

    @JsonValue
    public String toValue() {
        return this.name();
    }
}
