package com.example.msh.dto;

import com.fasterxml.jackson.annotation.JsonValue;

/**
 * Represents the transport-level delivery outcome of a sent message.
 * Compatible with the EbXml standard (HIS 1037:2011).
 */
public enum DeliveryState {

    /**
     * Awaiting confirmation by the receiver. Message may still be in transit.
     */
    UNCONFIRMED("Unconfirmed"),

    /**
     * Transport acknowledged by the receiver. Message has been accepted at transport level.
     */
    ACKNOWLEDGED("Acknowledged"),

    /**
     * Transport rejected by the receiver. Message was explicitly refused.
     */
    REJECTED("Rejected"),

    /**
     * Transport abandoned after repeated sending attempts failed.
     */
    ABANDONED("Abandoned");

    private final String value;

    DeliveryState(String value) {
        this.value = value;
    }

    @JsonValue
    public String getValue() {
        return value;
    }
}
