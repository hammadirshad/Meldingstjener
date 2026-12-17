package com.example.msh.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * A single error entry within {@link ApprecInfo#getAppRecErrorList()}.
 */
@Getter
@Setter
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class AppRecErrorInfo {

    /**
     * Error code from FinnKode 8258 / HIS 80415.
     */
    private String errorCode;

    /**
     * Human-readable description of the error.
     */
    private String errorText;

    /**
     * XPath or field reference indicating the location in the original document
     * that caused the error.
     */
    private String locationDescription;
}
