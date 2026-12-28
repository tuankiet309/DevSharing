package com.dev.sharing.identityservice.entity;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "oauth2_clients")
@Getter
@Setter
@NoArgsConstructor
public class Oauth2Client {

  @Id
  @GeneratedValue(strategy = GenerationType.IDENTITY)
  @Column(name = "id")
  private Long id;

  @Column(name = "client_id", nullable = false, unique = true, length = 100)
  private String clientId;

  // stored with an encoder prefix, e.g. {noop}secret or {bcrypt}$2a$10$...
  @Column(name = "client_secret", nullable = false)
  private String clientSecret;

  @Column(name = "client_name", nullable = false, length = 200)
  private String clientName;

  @Column(name = "description", columnDefinition = "TEXT")
  private String description;

  @Column(name = "require_authorization_consent")
  private Boolean requireAuthorizationConsent;

  @Column(name = "require_proof_key")
  private Boolean requireProofKey;

  // in seconds; null means Spring's default
  @Column(name = "access_token_time_to_live")
  private Integer accessTokenTimeToLive;

  // in seconds; null means Spring's default
  @Column(name = "refresh_token_time_to_live")
  private Integer refreshTokenTimeToLive;

  @Column(name = "is_active")
  private Boolean active;

  @Column(name = "created_by")
  private Long createdBy;

  @Column(name = "created_at", insertable = false, updatable = false)
  private Instant createdAt;

  @Column(name = "updated_at", insertable = false)
  private Instant updatedAt;

  @ElementCollection
  @CollectionTable(name = "oauth2_client_auth_methods", joinColumns = @JoinColumn(name = "client_id"))
  @Column(name = "auth_method", nullable = false, length = 50)
  private Set<String> authMethods = new HashSet<>();

  @ElementCollection
  @CollectionTable(name = "oauth2_client_grant_types", joinColumns = @JoinColumn(name = "client_id"))
  @Column(name = "grant_type", nullable = false, length = 50)
  private Set<String> grantTypes = new HashSet<>();

  @ElementCollection
  @CollectionTable(name = "oauth2_client_redirect_uris", joinColumns = @JoinColumn(name = "client_id"))
  @Column(name = "redirect_uri", nullable = false, length = 500)
  private Set<String> redirectUris = new HashSet<>();

  @ElementCollection
  @CollectionTable(name = "oauth2_client_scopes", joinColumns = @JoinColumn(name = "client_id"))
  @Column(name = "scope", nullable = false, length = 100)
  private Set<String> scopes = new HashSet<>();
}
