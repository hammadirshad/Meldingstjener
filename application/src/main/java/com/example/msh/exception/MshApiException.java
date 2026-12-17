package com.example.msh.exception;

import com.example.msh.dto.response.MshApiProblemDetails;
import java.nio.charset.Charset;
import lombok.Getter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.client.HttpClientErrorException;

public class MshApiException extends HttpClientErrorException {
  @Getter private final MshApiProblemDetails errorResponse;

  public MshApiException(
      String message,
      HttpStatusCode statusCode,
      String statusText,
      HttpHeaders headers,
      byte[] body,
      Charset responseCharset,
      MshApiProblemDetails errorResponse) {
    super(message, statusCode, statusText, headers, body, responseCharset);
    this.errorResponse = errorResponse;
  }
}
