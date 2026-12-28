package com.dev.sharing.identityservice.client;

import com.dev.sharing.common.api.response.ApiResponse;
import com.dev.sharing.identityservice.client.config.NotificationClientConfig;
import com.dev.sharing.identityservice.client.payload.request.SendNotificationRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(
    name = "notification-service",
    configuration = NotificationClientConfig.class
)
public interface NotificationClient {

  @PostMapping(value = "/internal/api/v1/notifications")
  public ResponseEntity<String> sendNotification(@RequestBody SendNotificationRequest request);
}
