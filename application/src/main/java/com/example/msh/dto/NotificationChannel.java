package com.example.msh.dto;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Specifies the channel through which EDI 2.0 should deliver notifications.
 */
public enum NotificationChannel {

    /**
     * Client polls the {@code GET /notifications} endpoint for new notifications.
     */
    API("Api"),

    /**
     * Client consumes a Kafka topic (NHN-internal only).
     */
    KAFKA("Kafka");

    private final String value;

    NotificationChannel(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
