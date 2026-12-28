package com.dev.sharing.notificationservice.dto.request;

import com.dev.sharing.notificationservice.model.NotificationChannel;
import lombok.Data;

@Data
public class SendNotificationRequestDto {

  private String recipient;
  private NotificationChannel channel;
  private String subject;
  private String message;
}
