package com.example.msh.dto.request;


import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * Request body for {@code POST /messages}.
 *
 * <p>Submits a business document to be sent to one or more receivers. The document
 * must be Base64-encoded XML. Maximum size is 35 MB.</p>
 */
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SendMessageRequest {

    /**
     * HER-Id of the message sender. Required.
     */
    @NotNull
    private Integer senderHerId;

    /**
     * HER-Ids of the intended receivers. At least one is required.
     */
    @NotEmpty
    private List<Integer> receiverHerIds;

    /**
     * Base64-encoded XML business document. Required.
     * Max size: 35 MB.
     */
    @NotBlank
    private String businessDocument;

    /**
     * MIME type of the payload. Currently only {@code "application/xml"} is supported.
     */
    @NotBlank
    @Builder.Default
    private String contentType = "application/xml";

    /**
     * Encoding of the payload. Currently only {@code "base64"} is supported.
     */
    @NotBlank
    @Builder.Default
    private String contentTransferEncoding = "base64";

    /**
     * Identifies the document type, e.g. a FinnKode 8279 value such as
     * {@code "DIALOG_HELSEFAGLIG"} or {@code "EPIKRISE"}.
     */
    @NotBlank
    private String messageTypeIdentificator;

    /**
     * Name of the calling EPJ/application.
     */
    @NotBlank
    private String applicationName;

    /**
     * Version of the calling EPJ/application.
     */
    @NotBlank
    private String applicationVersion;

    /**
     * Optional EbXml envelope overrides. Only set for non-standard exchange requirements.
     */
    @Valid
    private MessageTransportMetadataOverrides transportMetadataOverrides;
}
