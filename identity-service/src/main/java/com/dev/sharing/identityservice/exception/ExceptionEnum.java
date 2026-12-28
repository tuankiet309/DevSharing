package com.dev.sharing.identityservice.exception;

import com.dev.sharing.common.api.exception.DevSharingExceptionIfo;
import org.springframework.http.HttpStatus;

public enum ExceptionEnum implements DevSharingExceptionIfo {
  USERNAME_EXISTED_ERROR(
      "USERNAME_EXISTED_ERROR",
      "Username already existed",
      HttpStatus.BAD_REQUEST
  ),
  // a missing role means the seed data is missing, which the client cannot fix
  ROLE_NOT_FOUND_ERROR(
      "ROLE_NOT_FOUND_ERROR",
      "Role not found",
      HttpStatus.INTERNAL_SERVER_ERROR
  );

  private final String errorCode;
  private final String errorMessage;
  private final HttpStatus httpStatus;

  ExceptionEnum(String errorCode, String errorMessage, HttpStatus httpStatus) {
    this.errorCode = errorCode;
    this.errorMessage = errorMessage;
    this.httpStatus = httpStatus;
  }


  @Override
  public String getErrorCode() {
    return errorCode;
  }

  @Override
  public String getErrorMessage() {
    return errorMessage;
  }

  @Override
  public HttpStatus getHttpStatus() {
    return httpStatus;
  }
}
