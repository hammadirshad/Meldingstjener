package com.example.msh.dto;

/** Enumerates the possible notification types returned by {@code GET /notifications}. */
public enum NotificationType {

  /**
   * A new business document has been received and is ready for download.
   * Use relatedMessageId to retrieve message data from the GET /messages/{id}/*-endpoints.
   */
  NewMessage,

  /**
   * A new business document has been refused and not delivered.
   * The document is not available for download by the receiver.
   */
  RefusedMessage,

  /**
   * The send-state for an outgoing business document has been updated.
   */
  MessageSentStateUpdated,

  /**
   * The application receipt has been updated or received for an outgoing business document.
   */
  MessageApprecInfoUpdated,

  /**
   * The transport delivery state (DeliveryState) for an outgoing business document has been updated.
   */
  MessageDeliveryStateUpdated
}