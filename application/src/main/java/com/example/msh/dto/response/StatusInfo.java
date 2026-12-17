package com.example.msh.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.msh.dto.DeliveryState;

/**
 * Delivery status for one receiver of a sent message.
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class StatusInfo {

    /**
     * HER-Id of the receiver this status entry applies to.
     */
    private Integer receiverHerId;

    /**
     * Transport-level delivery outcome (EbXml acknowledgment state).
     */
    private DeliveryState transportDeliveryState;

    /**
     * {@code true} if the message was successfully handed over to the transport layer.
     * {@code false} means the MSH is still processing the message.
     */
    private Boolean sent;

    /**
     * Application receipt information if the receiver has responded with an AppRec.
     * {@code null} if no AppRec has been received yet.
     */
    private ApprecInfo apprecInfo;
}
