package com.dev.sharing.identityservice.client.config;

import feign.Logger;
import feign.Logger.Level;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class LoggingConfig {
  @Bean
  Logger.Level feignLoggerLevel()
  {
    return Level.FULL;
  }
}
