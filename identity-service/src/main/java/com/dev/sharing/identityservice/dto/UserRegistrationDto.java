package com.dev.sharing.identityservice.dto;


import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserRegistrationDto {
  @NotBlank(message = "{validation.username.required}")
  @Size(min = 3, max = 50, message = "{validation.username.size}")
  private String username;

  @NotBlank(message = "{validation.password.required}")
  @Size(min = 12, max = 28, message = "{validation.password.size}")
  private String password;

  @NotBlank(message = "{validation.email.required}")
  @Email(message = "{validation.email.invalid}")
  private String email;
}
