package com.example.cp;

import com.example.cp.model.CommunicationPartyDetail;
import com.example.cp.model.CommunicationPartyDetail.ParentOrganization;
import com.example.cp.model.CommunicationPartyDetail.ServiceDetails;
import com.example.cp.model.CommunicationPartyDetailModel;
import org.springframework.stereotype.Service;


@Service
public class CommunicationPartyMapper {
  public CommunicationPartyDetailModel createCommunicationPartyDetailModel(
      CommunicationPartyDetail communicationPartyDetail) {
    CommunicationPartyDetailModel details = new CommunicationPartyDetailModel();
    details.setHerId(communicationPartyDetail.getHerId());

    if (communicationPartyDetail.getName() != null) {
      details.setName(communicationPartyDetail.getName());
    }

    if (communicationPartyDetail.getServiceDetails() != null) {
      ServiceDetails serviceDetails = communicationPartyDetail.getServiceDetails();
      details.setSted(serviceDetails.getServiceSpecification());

      ParentOrganization parentOrganization = serviceDetails.getParentOrganization();
      details.setParentHerId(parentOrganization.getHerId());
      details.setParentName(parentOrganization.getName());
      if (parentOrganization.getOrganizationNumber() != null) {
        details.setParentOrganizationNumber(
            Integer.parseInt(parentOrganization.getOrganizationNumber()));
      }
    }

    if (communicationPartyDetail.getAmqpAddress() != null) {
      details.setAsynchronousQueueName(
          communicationPartyDetail.getAmqpAddress().getAmqpAsyncQueue());
      details.setSynchronousQueueName(communicationPartyDetail.getAmqpAddress().getAmqpSyncQueue());
      details.setErrorQueueName(communicationPartyDetail.getAmqpAddress().getAmqpErrorQueue());
      details.setSynchronousReplyQueueName(
          communicationPartyDetail.getAmqpAddress().getAmqpSyncReplyQueue());
    }

    details.setEdi(communicationPartyDetail.getEdiAddress());

    return details;
  }
}
