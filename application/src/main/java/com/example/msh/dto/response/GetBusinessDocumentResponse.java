package com.example.msh.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Response body from {@code GET /messages/{id}/business-document}.
 *
 * <p>The document is returned as a Base64-encoded byte array of the original XML.</p>
 */
@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class GetBusinessDocumentResponse {

    /**
     * Base64-encoded XML business document.
     * Decode to obtain the raw XML content.
     */
    private String businessDocument;

    /**
     * MIME type of the document. Typically {@code "application/xml"}.
     */
    private String contentType;

    /**
     * Transfer encoding, typically {@code "base64"}.
     */
    private String contentTransferEncoding;
}
