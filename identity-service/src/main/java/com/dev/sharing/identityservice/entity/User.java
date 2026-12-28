package com.dev.sharing.identityservice.entity;

import com.dev.sharing.identityservice.entity.enums.UserStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.util.ArrayList;
import java.util.List;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

@Entity
@Table(name = "users")
@Getter
@Setter
@NoArgsConstructor
@SuperBuilder
public class User extends BaseEntity {

  @Column(name = "username", nullable = false, length = 50)
  private String username;

  @Column(name = "email", nullable = false)
  private String email;

  @Column(name = "password", nullable = false)
  private String password;

  @Column(name = "firstname", length = 50)
  private String firstName;

  @Column(name = "lastname", length = 50)
  private String lastName;

  @Column(name = "phone_number", length = 15)
  private String phoneNumber;

  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false, length = 20)
  private UserStatus status;

  @Builder.Default
  @OneToMany(mappedBy = "user")
  private List<UserRole> userRoles = new ArrayList<>();
}
