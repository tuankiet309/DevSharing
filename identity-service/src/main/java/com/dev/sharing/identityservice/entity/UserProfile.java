package com.dev.sharing.identityservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "user_profile")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class UserProfile extends BaseEntity {

  @Column(name = "birthday", nullable = false)
  private LocalDate birthday;

  @Column(name = "gender", nullable = false, length = 10)
  private String gender;

  @Column(name = "address", nullable = false)
  private String address;

  @Column(name = "bio", nullable = false)
  private String bio;

  @Column(name = "avatar", nullable = false)
  private String avatar;

  @Column(name = "company", nullable = false)
  private String company;

  @Column(name = "year_of_experience", nullable = false)
  private Integer yearOfExperience;

  @Column(name = "education_level", nullable = false)
  private Integer educationLevel;

  @Column(name = "linkedin", nullable = false)
  private String linkedin;

  @Column(name = "facebook", nullable = false)
  private String facebook;

  @Column(name = "personal_website", nullable = false)
  private String personalWebsite;

  @OneToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "user_id", nullable = false)
  private User user;

  @Builder.Default
  @OneToMany(mappedBy = "profile")
  private List<UserSkill> skills = new ArrayList<>();

  @Builder.Default
  @OneToMany(mappedBy = "profile")
  private List<UserInterest> interests = new ArrayList<>();
}
