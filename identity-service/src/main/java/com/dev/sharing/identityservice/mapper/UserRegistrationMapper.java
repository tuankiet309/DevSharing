package com.dev.sharing.identityservice.mapper;

import com.dev.sharing.identityservice.dto.UserRegistrationDto;
import com.dev.sharing.identityservice.dto.response.UserRegistrationResponseDto;
import com.dev.sharing.identityservice.entity.User;
import org.mapstruct.Builder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;

@Mapper(
    componentModel = MappingConstants.ComponentModel.SPRING,
    unmappedTargetPolicy = ReportingPolicy.IGNORE,
    // build entities with the no-arg constructor + setters rather than Lombok's @SuperBuilder
    builder = @Builder(disableBuilder = true)
)
public interface UserRegistrationMapper {

  @Mapping(target = "password", source = "encodedPassword")
  @Mapping(target = "status", constant = "PENDING_ACTIVE")
  User toNewUser(UserRegistrationDto registrationDto, String encodedPassword);

  UserRegistrationResponseDto toRegistrationResponse(User user);
}
