package com.example.msh.dto.request;

import com.fasterxml.jackson.annotation.JsonInclude;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import java.util.List;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * Request body for {@code PUT /mshconfigurations}.
 *
 * <p>Contains one {@link MshConfiguration} object per HER-Id that should be configured.</p>
 */
@Getter
@Setter
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PutMshConfigurationsRequest {

    /**
     * List of per-HER-Id configurations. At least one entry is required.
     */
    @Valid
    @NotEmpty
    private List<MshConfiguration> configurations;
}
