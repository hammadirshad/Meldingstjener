package com.example.msh.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * Application receipt status. Values taken from HIS 80415 / OID=8258.\n\n- Ok = \"Ok\"\n\n-
 * Rejected = \"Avvist\"\n\n- OkErrorInMessagePart = \"Ok, feil i delmelding\" NB! Not supported as
 * of this writing.
 */
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AppRecError {

  /** Application receipt error code. Example: "E10" */
  private String errorCode;

  /** Details about the error. */
  private String details;

  /** Optional description (additional info about the error). */
  private String description;

  /** Optional OID reference for the error. */
  private String oid;
}
