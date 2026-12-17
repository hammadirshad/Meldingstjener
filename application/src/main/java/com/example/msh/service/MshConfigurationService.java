package com.example.msh.service;

import com.example.config.MshProperties;
import com.example.msh.dto.NotificationChannel;
import com.example.msh.dto.request.MshConfiguration;
import com.example.msh.dto.request.PutMshConfigurationsRequest;
import jakarta.annotation.PostConstruct;
import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Service
public class MshConfigurationService {
  private static final String FILTER_KEY_MESSAGE_FUNCTION = "MessageFunction";

  private final RestClient restClient;
  private final MshProperties mshProperties;

  public MshConfigurationService(
      @Qualifier("mshRestClient") RestClient restClient, MshProperties mshProperties) {
    this.restClient = restClient;
    this.mshProperties = mshProperties;
  }


  public void applyConfiguration(List<Integer> herIds) {
    log.info("[NHN MSH] Applying configuration for {} HER-Id(s): {}", herIds.size(), herIds);

    List<MshConfiguration> configurations = herIds.stream().map(this::buildConfiguration).toList();

    PutMshConfigurationsRequest request =
        PutMshConfigurationsRequest.builder().configurations(configurations).build();

    URI uri = getURIbuilder().build().toUri();
    restClient.put().uri(uri).body(request).retrieve().toBodilessEntity();

    log.info("[NHN MSH] Configuration successfully applied for HER-Ids: {}", herIds);
  }

  /**
   * Builds the MSH configuration for a single HER-Id with all required business rules:
   *
   * <ul>
   *   <li>{@code receiveNotificationChannel = Api}
   *   <li>{@code rejectMessageFilters.MessageFunction} contains {@code "EPIKRISE"}
   * </ul>
   *
   * <p>Extend this method to add further {@code MessageFunction} codes or other filters.
   *
   * @param herId the HER-Id to configure
   * @return the configuration object ready for submission
   */
  public MshConfiguration buildConfiguration(Integer herId) {
    Map<String, List<String>> rejectFilters = new HashMap<>();
    rejectFilters.put(FILTER_KEY_MESSAGE_FUNCTION, mshProperties.getRejectMessage());

    return MshConfiguration.builder()
        .herId(herId)
        .receiveNotificationChannel(NotificationChannel.API)
        .rejectMessageFilters(rejectFilters)
        .clientLocked(mshProperties.isClientLocked())
        .build();
  }

  /**
   * Removes stored MSH configurations for the given HER-Ids.
   *
   * <p>Use this when decommissioning a communication party or when transferring responsibility to
   * another HelseID client. Call this before releasing the HER-Id.
   *
   * @param herIds HER-Ids whose configurations should be deleted
   */
  public void deleteConfigurations(List<Integer> herIds) {
    log.info("[NHN MSH] Deleting configuration for HER-Ids: {}", herIds);

    UriComponentsBuilder builder = getURIbuilder();
    herIds.forEach(id -> builder.queryParam("HerIds", id));
    URI uri = builder.build().toUri();

    restClient.delete().uri(uri).retrieve().toBodilessEntity();
  }

  private UriComponentsBuilder getURIbuilder() {
    return UriComponentsBuilder.fromUriString(mshProperties.getEndpoint())
        .path("/mshconfigurations");
  }
}
