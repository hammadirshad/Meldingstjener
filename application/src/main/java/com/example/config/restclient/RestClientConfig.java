package com.example.config.restclient;

import com.example.config.MshProperties;
import com.example.service.HelseIDDPoPClientCredentialTokenService;
import com.example.service.HelseIDDPoPClientCredentialTokenService.DPoPToken;
import java.io.IOException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.security.oauth2.client.autoconfigure.ConditionalOnOAuth2ClientRegistrationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Configuration
public class RestClientConfig {
  public static final String HEADER_API_VERSION = "api-version";
  private static final String HEADER_NHN_SOURCE_SYSTEM = "nhn-source-system";

  @Primary
  @Bean
  public RestClient restClient(RestClient.Builder builder) {
    return builder
        .defaultStatusHandler(
            status -> status.value() == HttpStatus.UNAUTHORIZED.value(),
            new HelseIdErrorResponseErrorHandler())
        .build();
  }

  @Bean(name = "mshRestClient")
  @ConditionalOnOAuth2ClientRegistrationProperties
  public RestClient mshRestClient(
      RestClient.Builder builder,
      MshProperties properties,
      @Qualifier("mshHelseIdApiClientCredentialTokenService")
          HelseIDDPoPClientCredentialTokenService helseIDDPoPClientCredentialTokenService) {
    return builder
        .requestInterceptor(
            new HelseIDDPoPClientCredentialInterceptor(helseIDDPoPClientCredentialTokenService))
        .defaultHeader(HEADER_API_VERSION, properties.getApiVersion())
        .defaultHeader(
            HEADER_NHN_SOURCE_SYSTEM,
            properties.getApplicationName() + "," + properties.getApplicationVersion())
        .defaultStatusHandler(
            HttpStatusCode::isError,
            new MSHErrorResponseErrorHandler())
        .build();
  }

  @Bean(name = "cpRestClient")
  @ConditionalOnOAuth2ClientRegistrationProperties
  public RestClient cpRestClient(
      RestClient.Builder builder,
      @Qualifier("cpHelseIDClientCredentialTokenService")
          HelseIDDPoPClientCredentialTokenService helseIDDPoPClientCredentialTokenService) {
    return builder
        .requestInterceptor(
            new HelseIDDPoPClientCredentialInterceptor(helseIDDPoPClientCredentialTokenService))
        .defaultStatusHandler(
            status -> status.value() == HttpStatus.UNAUTHORIZED.value(),
            new HelseIdErrorResponseErrorHandler())
        .build();
  }

  @RequiredArgsConstructor
  public static class HelseIDDPoPClientCredentialInterceptor
      implements ClientHttpRequestInterceptor {
    private final HelseIDDPoPClientCredentialTokenService helseIdDPoPClientCredentialTokenService;

    @Override
    public ClientHttpResponse intercept(
        HttpRequest request, byte[] body, ClientHttpRequestExecution execution) throws IOException {
      String requestURI =
          UriComponentsBuilder.fromUri(request.getURI()).replaceQuery(null).build().toUriString();

      String requestMethod = request.getMethod().name();

      DPoPToken dPoPToken =
          helseIdDPoPClientCredentialTokenService.getAccessToken(requestURI, requestMethod);
      final String oauth2token = dPoPToken.getTokenValue();
      final String dPoPHeader = dPoPToken.getDPoPHeader();

      request.getHeaders().add(HttpHeaders.AUTHORIZATION, "DPoP " + oauth2token);
      request.getHeaders().add("DPoP", dPoPHeader);
      return execution.execute(request, body);
    }
  }
}
