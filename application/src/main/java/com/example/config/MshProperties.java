package com.example.config;

import java.util.List;
import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties("nhn.msh")
@Getter
public class MshProperties {
  @Setter private String endpoint = "https://api.tjener.test.melding.nhn.no";
  private final String apiVersion = "3";
  private final String applicationName = "Meldingstjener client";
  private final String applicationVersion = "0.0.1";

  /**
   * If {@code true}, only the HelseID client that set this configuration may
   * interact on behalf of this HER-Id. Other clients receive HTTP 423 Locked.
   */
  @Setter private boolean clientLocked = true;

  @Setter private List<String> rejectMessage = List.of("EPIKRISE");
}
