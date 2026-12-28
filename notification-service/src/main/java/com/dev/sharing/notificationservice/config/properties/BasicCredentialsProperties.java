package com.dev.sharing.notificationservice.config.properties;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@NoArgsConstructor
@Configuration
@ConfigurationProperties(prefix ="basic.credentials" )
public class BasicCredentialsProperties {
  private String username;
  private String password;

}
