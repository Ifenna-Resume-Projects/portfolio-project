package com.ifenna.portfolio.project;

import java.util.Arrays;
import java.util.Locale;

import com.fasterxml.jackson.annotation.JsonValue;
import com.ifenna.portfolio.content.ContentException;

public enum ProjectStatus {
    IDEA, BUILDING, SHIPPED, PARKED;

    @JsonValue
    public String value() {
        return name().toLowerCase(Locale.ROOT);
    }

    static ProjectStatus from(String source, String text) {
        return Arrays.stream(values())
                .filter(status -> status.value().equals(text))
                .findFirst()
                .orElseThrow(() -> new ContentException(source,
                        "'status' must be idea, building, shipped or parked, not '" + text + "'"));
    }
}
