package com.example.msh.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * Optional EbXml envelope overrides specific to the AppRec endpoint.
 *
 * <p>Extends the base transport overrides with the ability to explicitly set the transport-level
 * sender and receiver HER-Ids. Only use in exceptional cases (e.g. NAV communication on level 1 in
 * AR).
 */
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AppRecTransportMetadataOverrides {
  /** If not set, value according to HIS 1037:2011 will be generated. */
  private String cpaId;

  /** OIf not set, value according to HIS 1037:2011 will be generated. */
  private String conversationId;

  /** If not set, value according to HIS 1209:2018 will be generated. */
  private String serviceType;

  /** If not set, value will be resolved from BusinessDocument. */
  private String action;

  /** If not set, value according to HIS 1209:2018 will be generated. */
  private String senderRole;

  /** f not set, value according to HIS 1209:2018 will be generated. */
  private String receiverRole;

  /**
   * Overrides the transport-level receiver of the AppRec shipment / EbXml envelope. Only use when
   * the receiver does not follow HIS 1153:2017.
   */
  private Integer transportReceiverHerId;

  /**
   * Overrides the transport-level sender of the AppRec shipment / EbXml envelope. Only use when the
   * receiver does not follow HIS 1153:2017.
   */
  private Integer transportSenderHerId;

  /**
   * If {@code true}, the XML payload will be Gzip-compressed before encryption. Required by some
   * receivers (e.g. NAV).
   */
  private Boolean compressPayload;

  /**
   * Some systems use a middleware between application and messagehandler. Name can be provided
   * here.
   */
  private Boolean middlewareName;

  /**
   * Some systems use a middleware between application and messagehandler. Version can be provided
   * here.
   */
  private Boolean middlewareVersion;
}
