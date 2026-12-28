package com.dev.sharing.identityservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.time.Instant;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "user_verification")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class UserVerification extends BaseEntity {

  @Column(name = "verification_code", nullable = false, length = 50)
  private String verificationCode;

  @Column(name = "expired_at", nullable = false)
  private Instant expiredAt;

  @Column(name = "channel", nullable = false, length = 20)
  private String channel;

  // null until the user completes verification
  @Column(name = "verified_at")
  private Instant verifiedAt;

  @Column(name = "receiver", nullable = false)
  private String receiver;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;
}
