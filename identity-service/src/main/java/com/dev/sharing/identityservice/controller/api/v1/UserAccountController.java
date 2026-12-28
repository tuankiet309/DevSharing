package com.dev.sharing.identityservice.controller.api.v1;

import com.dev.sharing.common.api.response.ApiResponse;
import com.dev.sharing.identityservice.dto.UserRegistrationDto;
import com.dev.sharing.identityservice.dto.response.UserRegistrationResponseDto;
import com.dev.sharing.identityservice.service.UserAccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/api/v1/users/account")
@RequiredArgsConstructor
public class UserAccountController {

  private final UserAccountService userAccountService;

  @PostMapping
  public ResponseEntity<ApiResponse<UserRegistrationResponseDto>> registerUser(
      @Valid @RequestBody UserRegistrationDto userRegistrationDto) {
    return ResponseEntity.ok(
        ApiResponse.success(userAccountService.registerUser(userRegistrationDto)));
  }
}
