package com.dev.sharing.identityservice.config;

import java.time.Instant;
import java.util.Optional;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.auditing.DateTimeProvider;
import org.springframework.data.domain.AuditorAware;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.oauth2.jwt.Jwt;

@Configuration
@EnableJpaAuditing(auditorAwareRef = "auditorAware", dateTimeProviderRef = "auditingDateTimeProvider")
public class JpaAuditingConfig {

  public static final String USER_ID_CLAIM = "userId";

  // Used when there is no authenticated user, e.g. self-registration
  public static final Long SYSTEM_USER_ID = 0L;

  // Spring Data's default provider goes through LocalDateTime.now() and the JVM's zone;
  // Instant.now() keeps audit timestamps zone-independent
  @Bean
  public DateTimeProvider auditingDateTimeProvider() {
    return () -> Optional.of(Instant.now());
  }

  @Bean
  public AuditorAware<Long> auditorAware() {
    return () -> {
      Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
      if (authentication != null
          && authentication.getPrincipal() instanceof Jwt jwt
          && jwt.getClaims().get(USER_ID_CLAIM) instanceof Number userId) {
        return Optional.of(userId.longValue());
      }
      return Optional.of(SYSTEM_USER_ID);
    };
  }
}
