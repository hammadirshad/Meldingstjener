package com.example.msh.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response body from {@code POST /messages/{id}/apprec}.
 */
@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class SendApprecResponse {

    /**
     * Reference ID for the AppRec shipment.
     * The original message sender can use this ID to track the AppRec delivery.
     */
    private String id;
}
