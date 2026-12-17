package com.example.msh.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.example.msh.dto.AppRecStatus;

/**
 * Application receipt information returned as part of {@link StatusInfo}.
 *
 * <p>Populated only when the receiver has sent back an AppRec for the message.</p>
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ApprecInfo {

    /**
     * Status of the application receipt.
     * {@code Ok} means the receiver accepted the business document.
     */
    private AppRecStatus appRecStatus;

    /**
     * Detailed error codes when {@code appRecStatus} is {@code Rejected}.
     * Null or empty when the message was accepted.
     */
    private List<AppRecErrorInfo> appRecErrorList;
}
