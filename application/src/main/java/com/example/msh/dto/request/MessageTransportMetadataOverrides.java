package com.example.msh.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * Optional overrides for the EbXml transport envelope fields (HIS 1037:2011).
 *
 * <p>Only use when exchanging with parties that require non-standard envelope values (e.g. NAV
 * requires special {@code service}, {@code action}, {@code cpaId}, and Gzip compression).
 */
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class MessageTransportMetadataOverrides {

  /** If not set, value according to HIS 1037:2011 will be generated. */
  private String cpaId;

  /** OIf not set, value according to HIS 1037:2011 will be generated. */
  private String conversationId;

  /** If not set, value according to HIS 1209:2018 will be generated. */
  private String service;

  /** If not set, value according to HIS 1209:2018 will be generated. */
  private String serviceType;

  /** If not set, value will be resolved from BusinessDocument. */
  private String action;

  /** If not set, value according to HIS 1209:2018 will be generated. */
  private String senderRole;

  /** f not set, value according to HIS 1209:2018 will be generated. */
  private String receiverRole;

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
