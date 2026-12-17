package com.example.msh.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Collections;
import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Response body from {@code GET /notifications}.
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetNotificationsResponse {

    /**
     * List of notifications for the requested HER-Ids.
     * Empty list when there are no new notifications since the provided offset.
     */
    private List<Notification> notifications = Collections.emptyList();
}
