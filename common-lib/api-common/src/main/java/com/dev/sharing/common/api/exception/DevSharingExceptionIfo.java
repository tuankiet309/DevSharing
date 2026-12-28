package com.dev.sharing.common.api.exception;

import org.springframework.http.HttpStatus;

public interface DevSharingExceptionIfo {
  String getErrorCode();
  String getErrorMessage();
  HttpStatus getHttpStatus();

}
