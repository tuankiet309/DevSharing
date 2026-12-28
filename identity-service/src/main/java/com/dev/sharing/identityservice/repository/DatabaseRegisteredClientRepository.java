package com.dev.sharing.identityservice.repository;

import com.dev.sharing.identityservice.entity.Oauth2Client;
import java.time.Duration;
import java.time.Instant;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.core.AuthorizationGrantType;
import org.springframework.security.oauth2.core.ClientAuthenticationMethod;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClient;
import org.springframework.security.oauth2.server.authorization.client.RegisteredClientRepository;
import org.springframework.security.oauth2.server.authorization.settings.ClientSettings;
import org.springframework.security.oauth2.server.authorization.settings.TokenSettings;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@RequiredArgsConstructor
public class DatabaseRegisteredClientRepository implements RegisteredClientRepository {

  private final Oauth2ClientRepository oauth2ClientRepository;

  @Override
  @Transactional
  public void save(RegisteredClient registeredClient) {
    Oauth2Client client = oauth2ClientRepository.findByClientId(registeredClient.getClientId())
        .map(existing -> {
          existing.setUpdatedAt(Instant.now());
          return existing;
        })
        .orElseGet(() -> {
          Oauth2Client created = new Oauth2Client();
          created.setActive(true);
          return created;
        });

    convertToEntity(registeredClient, client);
    oauth2ClientRepository.save(client);
  }

  // Lookups run inside security filters, outside any request transaction,
  // so the lazy collections must be read inside this one
  @Override
  @Transactional(readOnly = true)
  public RegisteredClient findById(String id) {
    long clientPk;
    try {
      clientPk = Long.parseLong(id);
    } catch (NumberFormatException ex) {
      return null;
    }
    return oauth2ClientRepository.findByIdAndActiveTrue(clientPk)
        .map(this::toRegisteredClient)
        .orElse(null);
  }

  @Override
  @Transactional(readOnly = true)
  public RegisteredClient findByClientId(String clientId) {
    return oauth2ClientRepository.findByClientIdAndActiveTrue(clientId)
        .map(this::toRegisteredClient)
        .orElse(null);
  }

  private void convertToEntity(RegisteredClient registeredClient, Oauth2Client client) {
    client.setClientId(registeredClient.getClientId());
    // Spring hands over the secret already encoded, so it is stored as-is
    client.setClientSecret(registeredClient.getClientSecret());
    client.setClientName(registeredClient.getClientName());

    ClientSettings clientSettings = registeredClient.getClientSettings();
    client.setRequireAuthorizationConsent(clientSettings.isRequireAuthorizationConsent());
    client.setRequireProofKey(clientSettings.isRequireProofKey());

    TokenSettings tokenSettings = registeredClient.getTokenSettings();
    client.setAccessTokenTimeToLive(
        Math.toIntExact(tokenSettings.getAccessTokenTimeToLive().toSeconds()));
    client.setRefreshTokenTimeToLive(
        Math.toIntExact(tokenSettings.getRefreshTokenTimeToLive().toSeconds()));

    // mutate the existing sets so Hibernate tracks them as the same collections
    client.getAuthMethods().clear();
    registeredClient.getClientAuthenticationMethods()
        .forEach(method -> client.getAuthMethods().add(method.getValue()));

    client.getGrantTypes().clear();
    registeredClient.getAuthorizationGrantTypes()
        .forEach(grantType -> client.getGrantTypes().add(grantType.getValue()));

    client.getRedirectUris().clear();
    client.getRedirectUris().addAll(registeredClient.getRedirectUris());

    client.getScopes().clear();
    client.getScopes().addAll(registeredClient.getScopes());
  }

  private RegisteredClient toRegisteredClient(Oauth2Client client) {
    ClientSettings.Builder clientSettings = ClientSettings.builder();
    if (client.getRequireAuthorizationConsent() != null) {
      clientSettings.requireAuthorizationConsent(client.getRequireAuthorizationConsent());
    }
    if (client.getRequireProofKey() != null) {
      clientSettings.requireProofKey(client.getRequireProofKey());
    }

    TokenSettings.Builder tokenSettings = TokenSettings.builder();
    if (client.getAccessTokenTimeToLive() != null) {
      tokenSettings.accessTokenTimeToLive(Duration.ofSeconds(client.getAccessTokenTimeToLive()));
    }
    if (client.getRefreshTokenTimeToLive() != null) {
      tokenSettings.refreshTokenTimeToLive(Duration.ofSeconds(client.getRefreshTokenTimeToLive()));
    }

    return RegisteredClient.withId(String.valueOf(client.getId()))
        .clientId(client.getClientId())
        .clientSecret(client.getClientSecret())
        .clientName(client.getClientName())
        .clientAuthenticationMethods(methods -> client.getAuthMethods()
            .forEach(method -> methods.add(new ClientAuthenticationMethod(method))))
        .authorizationGrantTypes(grantTypes -> client.getGrantTypes()
            .forEach(grantType -> grantTypes.add(new AuthorizationGrantType(grantType))))
        .redirectUris(redirectUris -> redirectUris.addAll(client.getRedirectUris()))
        .scopes(scopes -> scopes.addAll(client.getScopes()))
        .clientSettings(clientSettings.build())
        .tokenSettings(tokenSettings.build())
        .build();
  }
}
