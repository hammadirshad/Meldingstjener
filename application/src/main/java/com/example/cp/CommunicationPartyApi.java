package com.example.cp;

import com.example.config.CommunicationPartyProperties;
import com.example.cp.model.CommunicationPartyDetail;
import com.example.cp.model.CommunicationPartyDetailModel;
import java.util.Optional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@Slf4j
public class CommunicationPartyApi {
  private final RestClient restClient;
  private final CommunicationPartyProperties communicationPartyProperties;
  private final CommunicationPartyMapper communicationPartyMapper;


  public CommunicationPartyApi(
      @Qualifier("cpRestClient") RestClient restClient,
      CommunicationPartyProperties communicationPartyProperties,
      CommunicationPartyMapper communicationPartyMapper) {
    this.restClient = restClient;
    this.communicationPartyProperties = communicationPartyProperties;
    this.communicationPartyMapper = communicationPartyMapper;
  }

  public Optional<CommunicationPartyDetailModel> getCommunicationPartyDetails(Integer herId) {
    CommunicationPartyDetail communicationParty = getCommunicationParty(herId);
    if (communicationParty != null) {
      return Optional.of(
          communicationPartyMapper.createCommunicationPartyDetailModel(communicationParty));
    }
    return Optional.empty();
  }


  public CommunicationPartyDetail getCommunicationParty(Integer communicationPartyyHerId) {
    String uri = communicationPartyProperties.getBaseUri() + "/CommunicationParty/" + communicationPartyyHerId;
    ResponseEntity<CommunicationPartyDetail> responseEntity =
        restClient
            .get()
            .uri(uri)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .toEntity(CommunicationPartyDetail.class);
    log.debug("GET {}: {}", uri, responseEntity.getStatusCode());
    if (responseEntity.hasBody()) {
      return responseEntity.getBody();
    }
    return null;
  }
}
