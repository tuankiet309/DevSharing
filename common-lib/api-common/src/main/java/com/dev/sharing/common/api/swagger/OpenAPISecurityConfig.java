package com.dev.sharing.common.api.swagger;

import java.util.Collections;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class OpenAPISecurityConfig {

  private final OpenAPISecurityProperties properties;

  public OpenAPISecurityConfig(OpenAPISecurityProperties properties) {
    this.properties = properties;
  }

  @Bean
  @Order(Ordered.HIGHEST_PRECEDENCE)
  @Profile("!local")
  public SecurityFilterChain swaggerSecurityFilterChain(HttpSecurity http) throws Exception {
    http.securityMatcher(
            "/v3/api-docs/**"
        ).cors(
            AbstractHttpConfigurer::disable
        ).authorizeHttpRequests(authorize -> authorize.anyRequest().authenticated()
        ).httpBasic(Customizer.withDefaults())
        .authenticationManager(authentication -> {
          var usernamePasswordAuthenticationToken = (UsernamePasswordAuthenticationToken) authentication;
          var username = usernamePasswordAuthenticationToken.getPrincipal();
          var password = usernamePasswordAuthenticationToken.getCredentials().toString();
          if (username.equals(properties.getUsername()) && password.equals(properties.getPassword())) {
            return new UsernamePasswordAuthenticationToken(username, password,
                Collections.singleton(new SimpleGrantedAuthority("USER")));
          }
          return authentication;
        });
    return http.build();
  }
}
