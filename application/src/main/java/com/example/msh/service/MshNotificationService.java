package com.example.msh.service;

import com.example.config.MshProperties;
import com.example.msh.dto.request.DeleteNotificationsRequest;
import com.example.msh.dto.response.GetNotificationsResponse;
import com.example.msh.dto.response.GetUnreadNotificationsResponse;
import java.net.URI;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Service
public class MshNotificationService {
  private final RestClient restClient;
  private final MshProperties mshProperties;
  public static final int DEFAULT_NOTIFICATIONS_TO_FETCH = 100;

  public MshNotificationService(
      @Qualifier("mshRestClient") ObjectProvider<RestClient> restClient,
      MshProperties mshProperties) {
    this.restClient = restClient.getIfAvailable();
    this.mshProperties = mshProperties;
  }

  public GetUnreadNotificationsResponse getNotifications(Integer receiverHerId) {
    List<Integer> herIds = List.of(receiverHerId);
    UriComponentsBuilder builder =
        UriComponentsBuilder.fromUriString(mshProperties.getEndpoint())
            .queryParam("NotificationsToFetch", DEFAULT_NOTIFICATIONS_TO_FETCH)
            .path("/notifications/unread");

    herIds.forEach(id -> builder.queryParam("HerIds", id));

    URI uri = builder.build().toUri();

    ResponseEntity<GetUnreadNotificationsResponse> responseEntity =
        restClient
            .get()
            .uri(uri)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .toEntity(GetUnreadNotificationsResponse.class);

    log.debug("GET {}: {}", uri, responseEntity.getStatusCode());

    if (responseEntity.hasBody()) {
      return responseEntity.getBody();
    }
    return new GetUnreadNotificationsResponse();
  }

  public GetNotificationsResponse getNotifications(Integer receiverHerId, Integer offset) {
    List<Integer> herIds = List.of(receiverHerId);
    UriComponentsBuilder builder =
        UriComponentsBuilder.fromUriString(mshProperties.getEndpoint())
            .queryParam("Offset", offset)
            .queryParam("NotificationsToFetch", DEFAULT_NOTIFICATIONS_TO_FETCH)
            .path("/notifications");

    herIds.forEach(id -> builder.queryParam("HerIds", id));

    URI uri = builder.build().toUri();

    ResponseEntity<GetNotificationsResponse> responseEntity =
        restClient
            .get()
            .uri(uri)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .toEntity(GetNotificationsResponse.class);

    log.debug("GET {}: {}", uri, responseEntity.getStatusCode());

    if (responseEntity.hasBody()) {
      return responseEntity.getBody();
    }
    return new GetNotificationsResponse();
  }

  public void deleteNotifications(List<String> notificationIds) {
    UriComponentsBuilder builder =
        UriComponentsBuilder.fromUriString(mshProperties.getEndpoint())
            .path("/notifications/delete");

    DeleteNotificationsRequest request =
        DeleteNotificationsRequest.builder().notificationIds(notificationIds).build();

    URI uri = builder.build().toUri();

    ResponseEntity<?> responseEntity =
        restClient
            .post()
            .uri(uri)
            .contentType(MediaType.APPLICATION_JSON)
            .accept(MediaType.APPLICATION_JSON)
            .body(request)
            .retrieve()
            .toBodilessEntity();

    log.debug("POST {}: {}", uri, responseEntity.getStatusCode());
  }
}
