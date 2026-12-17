package com.example.msh.dto.response;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import java.util.Map;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class MshApiProblemDetails {
  private String type;

  private String title;

  private Integer status;

  private String detail;

  private String instance;

  private String errorCode;

  private String requestId;

  private String timestamp;
}
