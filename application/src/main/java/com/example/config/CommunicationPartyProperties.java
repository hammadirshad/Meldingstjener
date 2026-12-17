package com.example.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("nhn.cp")
@Getter
public class CommunicationPartyProperties {
  @Setter private String endpoint = "https://cpapi.test.grunndata.nhn.no";
  private final String version = "v1";

  public String getBaseUri() {
    return endpoint + "/api/" + version;
  }
}
