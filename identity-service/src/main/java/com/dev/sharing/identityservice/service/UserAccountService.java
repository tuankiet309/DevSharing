package com.dev.sharing.identityservice.service;

import com.dev.sharing.identityservice.dto.UserRegistrationDto;
import com.dev.sharing.identityservice.dto.response.UserRegistrationResponseDto;

public interface UserAccountService {

  UserRegistrationResponseDto registerUser(UserRegistrationDto registrationDto);
}
