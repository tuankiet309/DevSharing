package com.dev.sharing.notificationservice.service;

import com.dev.sharing.notificationservice.dto.request.SendNotificationRequestDto;

public interface NotificationService {

  String send(SendNotificationRequestDto request);
}
