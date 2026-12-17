package com.example.msh.dto.response;
import com.example.msh.dto.NotificationType;
import com.example.utils.FlexibleLocalDateTimeDeserializer;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.annotation.JsonDeserialize;

/** A single notification returned by {@code GET /notifications}. */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class Notification {
    /** The id of this Notification. */
    private String notificationId;

    /**
     * The id of the message related to this notification. Use this with the {@code GET
     * /messages/{id}/*} endpoints.
     */
    private String relatedMessageId;

    /** Type of notification event. */
    private NotificationType type;

    /** The HER-Id of the receiver this notification is for. */
    private Integer notificationReceiverHerId;

    /** The HER-Id of the party that triggered the notification (e.g. the sender). */
    private Integer notificationTriggeredByHerId;

    /** Description of the notification. */
    private String description;

    /** Datetime offset when the notification was created. */
    @JsonDeserialize(using = FlexibleLocalDateTimeDeserializer.class)
    private LocalDateTime createdAt;

    /**
     * Offset value for this notification. Pass this as the {@code Offset} query parameter in
     * subsequent requests to avoid receiving duplicate notifications.
     */
    private Long offset;
}
