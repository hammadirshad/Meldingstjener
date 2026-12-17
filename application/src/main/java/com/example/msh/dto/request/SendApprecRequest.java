package com.example.msh.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.List;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import com.example.msh.dto.AppRecStatus;

/**
 * Request body for {@code POST /messages/{id}/apprec}.
 *
 * <p>EDI 2.0 will generate and send a standard AppRec XML document on the caller's behalf.
 * The {@code appRecSenderHerId} must be one of the business-document receivers of the
 * original message.</p>
 */
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SendApprecRequest {

    /**
     * HER-Id of the AppRec business-document sender.
     * Must be a receiver of the original message. Required.
     */
    @NotNull
    private Integer appRecSenderHerId;

    /**
     * Application receipt status. Required.
     * If {@code Rejected}, {@link #appRecErrorList} must also be provided.
     */
    @NotNull
    private AppRecStatus appRecStatus;

    /**
     * List of error details. Required when {@code appRecStatus == Rejected}.
     */
    @Valid
    private List<AppRecError> appRecErrorList;

    /**
     * Name of the calling EPJ/application. Required.
     */
    @NotBlank
    private String applicationName;

    /**
     * Version of the calling EPJ/application. Required.
     */
    @NotBlank
    private String applicationVersion;

    /**
     * Optional EbXml envelope overrides. Rarely needed; see documentation.
     */
    @Valid
    private AppRecTransportMetadataOverrides transportMetadataOverrides;
}
