package com.example.config.restclient;

import com.example.msh.dto.response.MshApiProblemDetails;
import com.example.msh.exception.MshApiException;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.StringJoiner;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.util.StreamUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.ObjectMapper;

@Slf4j
public class MSHErrorResponseErrorHandler implements RestClient.ResponseSpec.ErrorHandler {

  private final ObjectMapper objectMapper = new ObjectMapper();

  @Override
  public void handle(HttpRequest request, ClientHttpResponse response) throws IOException {

    HttpStatusCode statusCode = response.getStatusCode();
    HttpHeaders headers = response.getHeaders();
    byte[] responseBody = StreamUtils.copyToByteArray(response.getBody());
    String rawBody = new String(responseBody, StandardCharsets.UTF_8);

    MediaType contentType = headers.getContentType();
    Charset charset = contentType != null ? contentType.getCharset() : null;

    if (HttpStatus.UNAUTHORIZED.equals(statusCode)
        && headers.containsHeader(HttpHeaders.WWW_AUTHENTICATE)) {

      throw HttpClientErrorException.create(
          headers.getFirst(HttpHeaders.WWW_AUTHENTICATE),
          statusCode,
          response.getStatusText(),
          headers,
          responseBody,
          charset);
    }

    log.warn("[NHN MSH] API error response: status={}, body={}", statusCode, rawBody);

    MshApiProblemDetails errorResponse = null;

    if (StringUtils.hasText(rawBody)) {
      try {
        errorResponse = objectMapper.readValue(rawBody, MshApiProblemDetails.class);
      } catch (Exception parseException) {
        log.debug("[NHN MSH] Could not parse error body as MshApiProblemDetails", parseException);
      }
    }

    String message = buildErrorMessage(statusCode, errorResponse, rawBody);

    throw new MshApiException(
        message,
        statusCode,
        response.getStatusText(),
        headers,
        responseBody,
        charset,
        errorResponse);
  }

  private String buildErrorMessage(
      HttpStatusCode statusCode, MshApiProblemDetails errorResponse, String rawBody) {

    StringBuilder message =
        new StringBuilder()
            .append("NHN MSH API request failed (HTTP ")
            .append(statusCode.value())
            .append(")");

    if (errorResponse == null) {
      if (StringUtils.hasText(rawBody)) {
        message.append(": ").append(rawBody);
      }
      return message.toString();
    }

    if (StringUtils.hasText(errorResponse.getTitle())) {
      message.append(": ").append(errorResponse.getTitle());
    }

    if (StringUtils.hasText(errorResponse.getDetail())) {
      message.append(". ").append(errorResponse.getDetail());
    }

    StringJoiner metadata = new StringJoiner(", ");

    if (errorResponse.getErrorCode() != null) {
      metadata.add("Error code: " + errorResponse.getErrorCode());
    }

    if (StringUtils.hasText(errorResponse.getRequestId())) {
      metadata.add("Request ID: " + errorResponse.getRequestId());
    }

    if (metadata.length() > 0) {
      message.append(" [").append(metadata).append("]");
    }

    return message.toString();
  }
}
