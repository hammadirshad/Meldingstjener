package com.example.config;

import com.example.security.dpop.DPoPProofBuilder;
import com.example.service.HelseIDDPoPClientCredentialTokenService;
import java.time.Duration;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.security.oauth2.client.autoconfigure.ConditionalOnOAuth2ClientRegistrationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.oauth2.client.OAuth2AuthorizedClientService;
import org.springframework.security.oauth2.client.endpoint.OAuth2AccessTokenResponseClient;
import org.springframework.security.oauth2.client.endpoint.OAuth2ClientCredentialsGrantRequest;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ClientRegistrationRepository;

@Configuration
@ConditionalOnOAuth2ClientRegistrationProperties
@RequiredArgsConstructor
public class HelseIDClientCredentialConfiguration {
  private static final Duration TOKEN_EXPIRY_BUFFER = Duration.ofMinutes(2);
  private final OAuth2AuthorizedClientService authorizedClientService;
  private final ClientRegistrationRepository clientRegistrationRepository;
  private final OAuth2AccessTokenResponseClient<OAuth2ClientCredentialsGrantRequest>
      dPoPTokenResponseClient;
  private final DPoPProofBuilder dPoPProofBuilder;

  private static final String HELSEID_MSH = "msh";
  private static final String HELSEID_CP = "cp";

  @Bean(name = "cpHelseIDClientCredentialTokenService")
  public HelseIDDPoPClientCredentialTokenService cpHelseIDClientCredentialTokenService() {
    return createTokenService(HELSEID_CP);
  }

  @Bean(name = "mshHelseIdApiClientCredentialTokenService")
  public HelseIDDPoPClientCredentialTokenService mshHelseIdApiClientCredentialTokenService() {
    return createTokenService(HELSEID_MSH);
  }

  private HelseIDDPoPClientCredentialTokenService createTokenService(String registrationName) {

    ClientRegistration clientRegistration =
        clientRegistrationRepository.findByRegistrationId(registrationName);

    return new HelseIDDPoPClientCredentialTokenService(
        clientRegistration,
        dPoPProofBuilder,
        authorizedClientService,
        dPoPTokenResponseClient,
        TOKEN_EXPIRY_BUFFER);
  }
}
