package com.example.msh.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response body from {@code POST /messages}.
 */
@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SendMessageResponse {

    /**
     * Reference ID for the message shipment.
     * Use this ID to track delivery status via {@code GET /messages/{id}/status}.
     */
    private String id;
}
