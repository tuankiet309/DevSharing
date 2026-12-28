package com.dev.sharing.identityservice.client.config;

import com.dev.sharing.identityservice.config.properties.NotificationInternalBasicCredentialsProperties;
import feign.Logger;
import feign.Logger.Level;
import feign.RequestInterceptor;
import java.util.Base64;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@RequiredArgsConstructor
public class NotificationClientConfig {
  private final NotificationInternalBasicCredentialsProperties properties;
  @Bean
  Logger.Level notificationClientLoggerLevel()
  {
    return Level.BASIC;
  }
  @Bean
  public RequestInterceptor requestInterceptorWithBasicAuth()
  {
    return requestTemplate -> {
      String username = properties.getUsername();
      String password = properties.getPassword();
      String authHeader = "Basic "+ Base64.getEncoder().encodeToString((username + ":" +password).getBytes());
      requestTemplate.header("Authorization", authHeader);
    };
  }
}
