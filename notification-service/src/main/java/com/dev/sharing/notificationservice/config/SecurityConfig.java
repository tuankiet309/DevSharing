package com.dev.sharing.notificationservice.config;

import com.dev.sharing.notificationservice.config.properties.BasicCredentialsProperties;
import java.util.Collections;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.annotation.Order;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.cors.CorsConfiguration;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {

  private final BasicCredentialsProperties properties;

  @Bean
  @Order(2)
  public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

    http.cors(c -> c.configurationSource(request -> {
      CorsConfiguration corsConfiguration = new CorsConfiguration();
      corsConfiguration.addAllowedOrigin("*");
      corsConfiguration.addAllowedHeader("*");
      corsConfiguration.addAllowedMethod("*");
      return corsConfiguration;
    }));
    http.csrf(AbstractHttpConfigurer::disable);
    http.authorizeHttpRequests(
        authorizeRequests -> authorizeRequests
            .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
            .anyRequest().authenticated()
    );
    http.oauth2ResourceServer(
        configurer -> configurer.jwt(
            Customizer.withDefaults()
        )
    );
    return http.build();
  }

  @Bean
  @Order(1)
  public SecurityFilterChain securityFilterChainBasicAuth(HttpSecurity http) throws Exception {
    http.csrf(AbstractHttpConfigurer::disable);
    http.authorizeHttpRequests(
        authorizeRequests -> authorizeRequests
            .requestMatchers("/swagger-ui/**", "/v3/api-docs/**").permitAll()
            .anyRequest().authenticated()
    );
    http.securityMatcher(request -> {
      String authHeader = request.getHeader("Authorization");
      return authHeader != null && authHeader.startsWith("Basic ");
    });
    http.httpBasic(
        Customizer.withDefaults()).authenticationManager(authentication -> {
      String username = authentication.getPrincipal().toString();
      String password = authentication.getCredentials().toString();
      if(username == null || password ==null)
        return authentication;
      if(properties.getUsername().equals(username) && properties.getPassword().equals(password))
        return new UsernamePasswordAuthenticationToken(username, password, Collections.emptyList());
      return authentication ;
    });
    return http.build();
  }
}
