package com.dev.sharing.identityservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "user_interest")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class UserInterest extends BaseEntity {

  @Column(name = "interest_name", nullable = false)
  private String interestName;

  @Column(name = "interest_level", nullable = false)
  private Integer interestLevel;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "profile_id", nullable = false)
  private UserProfile profile;
}
