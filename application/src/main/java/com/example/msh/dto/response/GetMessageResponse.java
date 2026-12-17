package com.example.msh.dto.response;

import com.example.utils.FlexibleLocalDateTimeDeserializer;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import tools.jackson.databind.annotation.JsonDeserialize;

/** Message object returned by NHN Meldingstjener API. */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetMessageResponse {

  /** Internal id of message. To be used when calling /messages/{id} endpoints. */
  private String id;

  /** Content type for the business document. Example: "application/xml" */
  private String contentType;

  /** HER-ids of receivers. */
  private List<Integer> receiverHerIds;

  /** HER-id of sender (not present if includeMetadata = false). */
  private Integer senderHerId;

  /** MsgId in business document (not present if includeMetadata = false). */
  private String businessDocumentId;

  /** GenDate in business document (not present if includeMetadata = false). */
  @JsonDeserialize(using = FlexibleLocalDateTimeDeserializer.class)
  private LocalDateTime businessDocumentGenDate;

  /** MsgType in business document. */
  private String businessDocumentMsgType;
}
