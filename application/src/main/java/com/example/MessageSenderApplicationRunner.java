package com.example;

import com.example.msh.dto.NotificationType;
import com.example.msh.dto.response.Notification;
import com.example.msh.service.MshConfigurationService;
import com.example.msh.service.MshMessageService;
import com.example.msh.service.MshNotificationService;
import jakarta.annotation.PostConstruct;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Profile;
import org.springframework.core.io.ClassPathResource;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
@Profile("default")
@Slf4j
public class MessageSenderApplicationRunner implements ApplicationRunner {
  private final MshMessageService mshMessageService;
  private final MshNotificationService mshNotificationService;
  private final MshConfigurationService mshConfigurationService;
  static final Integer meldingstjenerHerId = 1234567; /*Meldingstjener*/

  @PostConstruct
  public void applyConfigurationOnStartup() {
    mshConfigurationService.applyConfiguration(List.of(meldingstjenerHerId));
  }

  @Override
  public void run(ApplicationArguments args) throws IOException {

    // sendMessage();

    mshMessageService.getMessageStatus("92525f5d-ae19-4886-a94e-b6b84372d9db");
    //    mshMessageService.getMessage("042bd939-a0e3-4037-859c-fa2b426cf367");
    //    mshMessageService.getMessageBusinessDocument("042bd939-a0e3-4037-859c-fa2b426cf367");

    /*try {
      mshMessageService.markAsRead("042bd939-a0e3-4037-859c-fa2b426cf367", meldingstjenerHerId);
    } catch (MshApiException nhnApiException) {
      log.error(nhnApiException.getMessage(), nhnApiException);
      log.error(nhnApiException.getErrorResponse().toString());
    }*/
  }

  private void sendMessage() throws IOException {
    final Integer otherPartyHerId = 9876543;
    String msgId = UUID.randomUUID().toString();
    String xml = Files.readString(Path.of(new ClassPathResource("dialogmelding.xml").getURI()));

    xml =
        xml.replace(
            "<MsgId>618255cc-155e-49fc-a3ad-90e8432b8479</MsgId>", "<MsgId>" + msgId + "</MsgId>");

    mshMessageService.sendMessage(
        msgId, xml, "DIALOG_FORESPORSEL", meldingstjenerHerId, otherPartyHerId);
  }

  @Scheduled(fixedDelay = 30000, initialDelay = 1000)
  public void checkNotifications() {
    List<Notification> notifications =
        mshNotificationService.getNotifications(meldingstjenerHerId).getUnreadNotifications();

    List<String> notificationIdsToDelete = new ArrayList<>();
    for (Notification notification : notifications) {
      try {
        String ediMessageId = notification.getRelatedMessageId();
        LocalDateTime tid = notification.getCreatedAt();
        NotificationType notificationType = notification.getType();

        log.info(
            "Processing notification: ediMessageId={}, tid={}, notificationType={}",
            ediMessageId,
            tid,
            notificationType);

        if (notificationType == NotificationType.MessageApprecInfoUpdated
            || notificationType == NotificationType.MessageSentStateUpdated
            || notificationType == NotificationType.MessageDeliveryStateUpdated) {

          notificationIdsToDelete.add(notification.getNotificationId());
        }
      } catch (Exception e) {
        log.error(
            "Feil ved behandling av notifikasjon {} for HER-id {}",
            notification.getNotificationId(),
            meldingstjenerHerId,
            e);
      }
    }

    if (!notificationIdsToDelete.isEmpty()) {
      mshNotificationService.deleteNotifications(notificationIdsToDelete);
    }
  }
}
