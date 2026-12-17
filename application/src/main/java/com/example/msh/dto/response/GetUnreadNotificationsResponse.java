
package com.example.msh.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Collections;
import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;

/** Response body from {@code GET /notifications/unread}. */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetUnreadNotificationsResponse {

  /** Array of unread notifications. */
  private List<Notification> unreadNotifications = Collections.emptyList();
}
