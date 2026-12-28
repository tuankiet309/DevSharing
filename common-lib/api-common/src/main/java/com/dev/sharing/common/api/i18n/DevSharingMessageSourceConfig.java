package com.dev.sharing.common.api.i18n;

import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

@Configuration
public class DevSharingMessageSourceConfig {

  @Bean
  public MessageSource messageSource() {
    ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
    messageSource.setBasenames(
        "classpath:i18n/messages",
        "classpath:i18n/errors",
        "classpath:i18n/validations"
    );
    messageSource.setDefaultEncoding("UTF-8");
    // unsupported languages fall back to the default (English) files, not the server OS language
    messageSource.setFallbackToSystemLocale(false);
    return messageSource;
  }
}
