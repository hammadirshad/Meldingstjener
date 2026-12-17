package com.example.config.restclient;

import java.io.IOException;
import java.nio.charset.Charset;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.util.StreamUtils;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

public class HelseIdErrorResponseErrorHandler implements RestClient.ResponseSpec.ErrorHandler {

  @Override
  public void handle(HttpRequest request, ClientHttpResponse response) throws IOException {

    HttpHeaders headers = response.getHeaders();
    String message = headers.getFirst(HttpHeaders.WWW_AUTHENTICATE);

    MediaType contentType = headers.getContentType();
    Charset charset = contentType != null ? contentType.getCharset() : null;

    throw HttpClientErrorException.create(
        message,
        response.getStatusCode(),
        response.getStatusText(),
        headers,
        StreamUtils.copyToByteArray(response.getBody()),
        charset);
  }
}
