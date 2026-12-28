package com.dev.sharing.notificationservice.service.impl;

import com.dev.sharing.notificationservice.dto.request.SendNotificationRequestDto;
import com.dev.sharing.notificationservice.service.NotificationService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NotificationServiceImpl implements NotificationService {

  @Override
  public String send(SendNotificationRequestDto request) {
    log.debug("sending {} notification to {}", request.getChannel(), request.getRecipient());
    return "Notification queued for " + request.getRecipient() + " via " + request.getChannel();
  }
}
