package com.dev.sharing.notificationservice.controller;

import com.dev.sharing.notificationservice.dto.request.SendNotificationRequestDto;
import com.dev.sharing.notificationservice.service.NotificationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/internal/api/v1/notifications")
@RequiredArgsConstructor
@Slf4j
public class NotificationController {

  private final NotificationService notificationService;

  @GetMapping
  public ResponseEntity<String> getNotifications() {
    log.debug("some one call me");
    return ResponseEntity.ok("Hello");
  }

  @PostMapping
  public ResponseEntity<String> sendNotification(@RequestBody SendNotificationRequestDto request) {
    return ResponseEntity.ok(notificationService.send(request));
  }
}
