package com.example.cp.model;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.OffsetDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@JsonIgnoreProperties(ignoreUnknown = true)
public class CommunicationPartyDetail {

  @JsonProperty("herId")
  private Integer herId;

  @JsonProperty("name")
  private String name;

  @JsonProperty("type")
  private CommunicationPartyType type;

  @JsonProperty("serviceDetails")
  private ServiceDetails serviceDetails;

  @JsonProperty("currentSigningCertificate")
  private CertificateMetadata currentSigningCertificate;

  @JsonProperty("currentEncryptionCertificate")
  private CertificateMetadata currentEncryptionCertificate;

  @JsonProperty("email")
  private String email;

  @JsonProperty("homepageUrl")
  private String homepageUrl;

  @JsonProperty("phoneNumber")
  private String phoneNumber;

  @JsonProperty("faxNumber")
  private String faxNumber;

  @JsonProperty("ediAddress")
  private String ediAddress;

  @JsonProperty("fhirAddress")
  private String fhirAddress;

  @JsonProperty("postalAddress")
  private PostalAddress postalAddress;

  @JsonProperty("amqpTransportStatus")
  private AmqpTransportStatus amqpTransportStatus;

  @JsonProperty("amqpAddress")
  private AmqpAddress amqpAddress;

  @JsonProperty("validFrom")
  private OffsetDateTime validFrom;

  @JsonProperty("validTo")
  private OffsetDateTime validTo;

  @Getter
  @Setter
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class ServiceDetails {

    @JsonProperty("serviceType")
    private AdministrativeCode serviceType;

    @JsonProperty("serviceSpecification")
    private String serviceSpecification;

    @JsonProperty("parentOrganization")
    private ParentOrganization parentOrganization;
  }

  @Getter
  @Setter
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class ParentOrganization {

    /** The administrative code list id from finnkode. */
    @JsonProperty("name")
    private String name;

    @JsonProperty("herId")
    private Integer herId;

    @JsonProperty("organizationNumber")
    private String organizationNumber;
  }
  @Getter
  @Setter
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class AdministrativeCode {

    /** The administrative code list id from finnkode. */
    @JsonProperty("codeListId")
    private String codeListId;

    @JsonProperty("value")
    private String value;

    @JsonProperty("name")
    private String name;

    /** The url of the administrative code list in the finnkode API. */
    @JsonProperty("url")
    private String url;
  }

  @Getter
  @Setter
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class CertificateMetadata {

    @JsonProperty("thumbprint")
    private String thumbprint;

    @JsonProperty("validFrom")
    private OffsetDateTime validFrom;

    @JsonProperty("validTo")
    private OffsetDateTime validTo;
  }

  @Getter
  @Setter
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class PostalAddress {

    @JsonProperty("address")
    private String address;

    @JsonProperty("postalBox")
    private String postalBox;

    @JsonProperty("postalCode")
    private String postalCode;

    @JsonProperty("city")
    private String city;
  }

  @Getter
  @Setter
  @JsonIgnoreProperties(ignoreUnknown = true)
  public static class AmqpAddress {

    @JsonProperty("amqpSyncQueue")
    private String amqpSyncQueue;

    @JsonProperty("amqpSyncReplyQueue")
    private String amqpSyncReplyQueue;

    @JsonProperty("amqpAsyncQueue")
    private String amqpAsyncQueue;

    @JsonProperty("amqpErrorQueue")
    private String amqpErrorQueue;
  }


  @JsonIgnoreProperties(ignoreUnknown = true)
  enum CommunicationPartyType {
    Organization,
    Person,
    Service
  }

  enum AmqpTransportStatus {
    Inherited,
    Disabled,
    Enabled
  }
}