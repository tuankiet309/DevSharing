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
@Table(name = "user_skill")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class UserSkill extends BaseEntity {

  @Column(name = "skill_name", nullable = false)
  private String skillName;

  @Column(name = "proficiency_level", nullable = false)
  private Integer proficiencyLevel;

  @Column(name = "year_of_experience", nullable = false)
  private Integer yearOfExperience;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "profile_id", nullable = false)
  private UserProfile profile;
}
