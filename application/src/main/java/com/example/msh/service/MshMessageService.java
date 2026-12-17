package com.example.msh.service;

import com.example.config.MshProperties;
import com.example.msh.dto.AppRecStatus;
import com.example.msh.dto.request.AppRecError;
import com.example.msh.dto.request.AppRecTransportMetadataOverrides;
import com.example.msh.dto.request.MarkAsDownloadedRequest;
import com.example.msh.dto.request.MessageTransportMetadataOverrides;
import com.example.msh.dto.request.SendApprecRequest;
import com.example.msh.dto.request.SendMessageRequest;
import com.example.msh.dto.response.GetBusinessDocumentResponse;
import com.example.msh.dto.response.GetMessageResponse;
import com.example.msh.dto.response.GetStatusResponse;
import com.example.msh.dto.response.SendApprecResponse;
import com.example.msh.dto.response.SendMessageResponse;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

@Slf4j
@Service
/*
 * FLOW
 * Send Message(XML) -- return(MSH_ID) ->
 * Get Status   OUTGOING-MESSAGE_OR_APPREC(MSH_ID) -- return (status_info)
 * Get Message  INCOMMING_OUTGOING-MESSAGE_OR_APPREC(MSH_ID) -> return(MESSAGE_INFO)
 * Get Document INCOMMING_OUTGOING-MESSAGE_OR_APPREC(MSH_ID) -> return(XML_BASE64)
 *
 * */
public class MshMessageService {
  private final RestClient restClient;
  private final MshProperties mshProperties;

  public MshMessageService(
      @Qualifier("mshRestClient") ObjectProvider<RestClient> restClient,
      MshProperties mshProperties) {
    this.restClient = restClient.getIfAvailable();
    this.mshProperties = mshProperties;
  }

  public Optional<GetMessageResponse> getMessage(String meldingstjenerId) {
    URI uri =
        UriComponentsBuilder.fromUriString(mshProperties.getEndpoint())
            .path("/messages/{id}")
            .build(meldingstjenerId);

    ResponseEntity<GetMessageResponse> responseEntity =
        restClient
            .get()
            .uri(uri)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .toEntity(GetMessageResponse.class);

    log.debug("GET {}: {}", uri, responseEntity.getStatusCode());

    if (responseEntity.hasBody()) {
      return Optional.of(responseEntity.getBody());
    }
    return Optional.empty();
  }

  public Optional<GetStatusResponse> getMessageStatus(String meldingstjenerId) {
    URI uri =
        UriComponentsBuilder.fromUriString(mshProperties.getEndpoint())
            .path("/messages/{id}/status")
            .build(meldingstjenerId);

    ResponseEntity<GetStatusResponse> responseEntity =
        restClient
            .get()
            .uri(uri)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .toEntity(GetStatusResponse.class);

    log.debug("GET {}: {}", uri, responseEntity.getStatusCode());

    if (responseEntity.hasBody()) {
      return Optional.of(responseEntity.getBody());
    }
    return Optional.empty();
  }

  /**
   * @param meldingstjenerId Id from Message mshProperties.getEndpoint()
   * @return base64 encoded XML
   */
  public Optional<String> getMessageBusinessDocument(String meldingstjenerId) {
    URI uri =
        UriComponentsBuilder.fromUriString(mshProperties.getEndpoint())
            .path("/messages/{id}/business-document")
            .build(meldingstjenerId);

    ResponseEntity<GetBusinessDocumentResponse> responseEntity =
        restClient
            .get()
            .uri(uri)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .toEntity(GetBusinessDocumentResponse.class);

    log.debug("GET {}: {}", uri, responseEntity.getStatusCode());

    if (responseEntity.hasBody()) {
      GetBusinessDocumentResponse businessDocumentResponse = responseEntity.getBody();
      String businessDocument = businessDocumentResponse.getBusinessDocument();
      byte[] bytes = Base64.getDecoder().decode(businessDocument);
      return Optional.of(toUtf8StringWithoutBom(bytes));
    }
    return Optional.empty();
  }

  private String toUtf8StringWithoutBom(byte[] bytes) {
    boolean hasUtf8Bom =
        bytes.length >= 3
            && (bytes[0] & 0xFF) == 0xEF
            && (bytes[1] & 0xFF) == 0xBB
            && (bytes[2] & 0xFF) == 0xBF;

    int offset = hasUtf8Bom ? 3 : 0;

    return new String(bytes, offset, bytes.length - offset, StandardCharsets.UTF_8);
  }

  /**
   * @return GUID that used to lookup status
   */
  @SneakyThrows
  public SendMessageResponse sendMessage(
      String msgId, String xml, String msgFunction, Integer senderHerId, Integer receiverHerId) {
    String encodedXml = Base64.getEncoder().encodeToString(xml.getBytes());

    MessageTransportMetadataOverrides ebXml =
        MessageTransportMetadataOverrides.builder().compressPayload(false).build();

    SendMessageRequest request =
        SendMessageRequest.builder()
            .businessDocument(encodedXml)
            .contentType("application/xml")
            .contentTransferEncoding("base64")
            .transportMetadataOverrides(ebXml)
            .senderHerId(senderHerId)
            .receiverHerIds(List.of(receiverHerId))
            .applicationName(mshProperties.getApplicationName())
            .applicationVersion(mshProperties.getApplicationVersion())
            .messageTypeIdentificator(msgFunction)
            .build();

    URI uri =
        UriComponentsBuilder.fromUriString(mshProperties.getEndpoint())
            .path("/messages")
            .build()
            .toUri();

    ResponseEntity<SendMessageResponse> responseEntity =
        restClient
            .post()
            .uri(uri)
            .body(request)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .toEntity(SendMessageResponse.class);
    log.debug("POST {}: {}", uri, responseEntity.getStatusCode());

    if (responseEntity.hasBody()) {
      SendMessageResponse sendMessageResponse = responseEntity.getBody();
      log.info(
          "Melding med id {} ble sendt med meldingstjener-id {}",
          msgId,
          sendMessageResponse.getId());
      return sendMessageResponse;
    }
    return null;
  }

  public SendApprecResponse sendAppRecOK(String meldingstjenerId, Integer senderHerId) {
    return sendAppRec(meldingstjenerId, senderHerId, AppRecStatus.Ok, List.of());
  }

  public SendApprecResponse sendAppRecRejected(String meldingstjenerId, Integer senderHerId) {
    List<AppRecError> appRecErrors =
        List.of(
            AppRecError.builder()
                .errorCode("E10")
                .details("Bad XML")
                .description("Invalid message structure")
                .oid("2.16.578.1.12.4.1.1.8221")
                .build());
    return sendAppRec(meldingstjenerId, senderHerId, AppRecStatus.Rejected, appRecErrors);
  }

  /**
   * @param meldingstjenerId Id from Message mshProperties.getEndpoint()
   * @return GUID that used to lookup status
   */
  public SendApprecResponse sendAppRec(
      String meldingstjenerId,
      Integer senderHerId,
      AppRecStatus appRecStatus,
      List<AppRecError> appRecErrors) {

    AppRecTransportMetadataOverrides ebXml =
        AppRecTransportMetadataOverrides.builder().compressPayload(false).build();

    SendApprecRequest request =
        SendApprecRequest.builder()
            .appRecSenderHerId(senderHerId)
            .appRecStatus(appRecStatus)
            .appRecErrorList(appRecErrors)
            .transportMetadataOverrides(ebXml)
            .applicationName(mshProperties.getApplicationName())
            .applicationVersion(mshProperties.getApplicationVersion())
            .build();

    URI uri =
        UriComponentsBuilder.fromUriString(mshProperties.getEndpoint())
            .path("/messages/{id}/apprec")
            .build(meldingstjenerId);

    ResponseEntity<SendApprecResponse> responseEntity =
        restClient
            .post()
            .uri(uri)
            .contentType(MediaType.APPLICATION_JSON)
            .accept(MediaType.APPLICATION_JSON)
            .body(request)
            .retrieve()
            .toEntity(SendApprecResponse.class);
    log.debug("POST {}: {}", uri, responseEntity.getStatusCode());

    if (responseEntity.hasBody()) {
      return responseEntity.getBody();
    }

    return null;
  }

  /**
   * @param meldingstjenerId Id from Message mshProperties.getEndpoint()
   * @return HttpStatusCode
   */
  public HttpStatusCode markAsRead(String meldingstjenerId, Integer receiverHerId) {

    MarkAsDownloadedRequest request =
        MarkAsDownloadedRequest.builder().receiverHerId(receiverHerId).build();
    URI uri =
        UriComponentsBuilder.fromUriString(mshProperties.getEndpoint())
            .path("/messages/{id}/downloaded")
            .build(meldingstjenerId);

    ResponseEntity<Void> responseEntity =
        restClient
            .put()
            .uri(uri)
            .body(request)
            .contentType(MediaType.APPLICATION_JSON)
            .accept(MediaType.APPLICATION_JSON)
            .retrieve()
            .toBodilessEntity();
    log.debug("PUT {}: {}", uri, responseEntity.getStatusCode());
    return responseEntity.getStatusCode();
  }
}
