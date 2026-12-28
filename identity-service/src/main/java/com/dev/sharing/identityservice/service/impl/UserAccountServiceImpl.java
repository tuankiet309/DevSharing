package com.dev.sharing.identityservice.service.impl;

import com.dev.sharing.common.api.exception.DevSharingException;
import com.dev.sharing.identityservice.client.NotificationClient;
import com.dev.sharing.identityservice.client.payload.request.SendNotificationRequest;
import com.dev.sharing.identityservice.dto.UserRegistrationDto;
import com.dev.sharing.identityservice.dto.response.UserRegistrationResponseDto;
import com.dev.sharing.identityservice.entity.Role;
import com.dev.sharing.identityservice.entity.User;
import com.dev.sharing.identityservice.entity.UserRole;
import com.dev.sharing.identityservice.entity.UserVerification;
import com.dev.sharing.identityservice.entity.enums.RoleName;
import com.dev.sharing.identityservice.exception.ExceptionEnum;
import com.dev.sharing.identityservice.mapper.UserRegistrationMapper;
import com.dev.sharing.identityservice.model.UserAccountVerificationChanel;
import com.dev.sharing.identityservice.repository.RoleRepository;
import com.dev.sharing.identityservice.repository.UserRepository;
import com.dev.sharing.identityservice.repository.UserRoleRepository;
import com.dev.sharing.identityservice.repository.UserVerifationRepository;
import com.dev.sharing.identityservice.service.UserAccountService;
import feign.Client;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserAccountServiceImpl implements UserAccountService {

  private final UserRepository userRepository;
  private final RoleRepository roleRepository;
  private final UserRoleRepository userRoleRepository;
  private final PasswordEncoder passwordEncoder;
  private final UserRegistrationMapper userRegistrationMapper;
  private final UserVerifationRepository userVerifationRepository;
  private final NotificationClient notificationClient;

  @Override
  @Transactional
  public UserRegistrationResponseDto registerUser(UserRegistrationDto registrationDto) {
    log.info("[registerUser] Starting account registration for username: [{}]",
        registrationDto.getUsername());

    validateUsernameNotTaken(registrationDto.getUsername());
    Role consumerRole = getRole(RoleName.CONSUMER);
    User user = saveUser(registrationDto);
    saveUserRole(user, consumerRole);
    sendEmailVerification(user);

    log.info("[registerUser] Finish account registration for username: [{}]",
        registrationDto.getUsername());

    return userRegistrationMapper.toRegistrationResponse(user);
  }

  private void sendEmailVerification(User user) {
    try {

      Instant emailVerificationExpiredAt = Instant.now().plus(1, ChronoUnit.DAYS);
      UserVerification verification = UserVerification.builder()
          .verificationCode(UUID.randomUUID().toString()).user(user).channel(
              UserAccountVerificationChanel.EMAIL.name()).receiver(user.getEmail()).expiredAt(
              emailVerificationExpiredAt).build();
      userVerifationRepository.save(verification);
      String verificationEmailContent = verification.getVerificationCode();
      String sendTo = verification.getReceiver();
      String sendChanel = verification.getChannel();
      String subject = "Email Verification";
      SendNotificationRequest request = SendNotificationRequest.builder()
          .message(verificationEmailContent).channel(sendChanel).recipient(sendTo).subject(subject)
          .build();
      notificationClient.sendNotification(request);

    } catch (Exception e) {
      log.error(
          "(sendEmailVerifcation) Send email verication to user [{}] at email: [{}] failed with message: [{}]",
          user.getUsername(), user.getEmail(), e.getMessage());
    }
  }

  private void validateUsernameNotTaken(String username) {
    if (userRepository.existsByUsername(username)) {
      throw new DevSharingException(ExceptionEnum.USERNAME_EXISTED_ERROR,
          new Object[]{username});
    }
  }

  private Role getRole(RoleName roleName) {
    return roleRepository.findByRoleName(roleName)
        .orElseThrow(() -> new DevSharingException(ExceptionEnum.ROLE_NOT_FOUND_ERROR,
            new Object[]{roleName}));
  }

  private User saveUser(UserRegistrationDto registrationDto) {
    User user = userRegistrationMapper.toNewUser(registrationDto,
        passwordEncoder.encode(registrationDto.getPassword()));
    return userRepository.save(user);
  }

  private void saveUserRole(User user, Role role) {
    UserRole userRole = UserRole.builder()
        .user(user)
        .role(role)
        .build();
    userRoleRepository.save(userRole);
  }
}
