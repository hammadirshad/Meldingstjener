package com.example.msh.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import java.util.Map;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import com.example.msh.dto.NotificationChannel;

/**
 * Configuration for a single communication party (HER-Id) in EDI 2.0.
 *
 * <p>Part of the {@link PutMshConfigurationsRequest} payload sent to
 * {@code PUT /mshconfigurations}.</p>
 */
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MshConfiguration {

    /**
     * HER-Id of the communication party being configured. Required.
     */
    @NotNull
    private Integer herId;

    /**
     * Channel through which notifications for this HER-Id are consumed. Required.
     * Use {@code Api} for polling the {@code GET /notifications} endpoint.
     */
    @NotNull
    private NotificationChannel receiveNotificationChannel;

    /**
     * If {@code true}, only the HelseID client that set this configuration may
     * interact on behalf of this HER-Id. Other clients receive HTTP 423 Locked.
     */
    private Boolean clientLocked;

    /**
     * Dictionary of message-rejection filters.
     * Currently the only supported key is {@code "MessageFunction"}.
     * The value is a list of FinnKode 8279 codes that should be rejected.
     *
     * <p>Example:</p>
     * <pre>
     * {
     *   "MessageFunction": ["EPIKRISE", "SVAR_HIST"]
     * }
     * </pre>
     */
    private Map<String, List<String>> rejectMessageFilters;
}
