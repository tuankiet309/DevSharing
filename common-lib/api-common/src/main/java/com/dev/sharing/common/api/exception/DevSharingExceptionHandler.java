package com.dev.sharing.common.api.exception;

import com.dev.sharing.common.api.response.ApiResponse;
import java.util.HashMap;
import java.util.Map;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
@Slf4j
@RequiredArgsConstructor
public class DevSharingExceptionHandler {

  private static final String VALIDATION_ERROR = "VALIDATION_ERROR";
  private static final String VALIDATION_ERROR_DEFAULT_MESSAGE = "Request data is invalid";

  private final MessageSource messageSource;

  @ExceptionHandler(DevSharingException.class)
  public ResponseEntity<ApiResponse<?>> handleDevSharingException(DevSharingException ex) {
    DevSharingExceptionIfo exceptionIfo = ex.getExceptionIfo();
    String errorMessage = messageSource.getMessage(
        exceptionIfo.getErrorCode(),
        ex.getArgs(),
        exceptionIfo.getErrorMessage(),
        LocaleContextHolder.getLocale()
    );

    return ResponseEntity.status(exceptionIfo.getHttpStatus())
        .body(ApiResponse.error(errorMessage, exceptionIfo.getErrorCode()));
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiResponse<?>> handleMethodArgumentNotValidException(
      MethodArgumentNotValidException ex) {

    Map<String, String> errors = new HashMap<>();
    ex.getBindingResult().getFieldErrors()
        .forEach(error -> errors.putIfAbsent(error.getField(), error.getDefaultMessage()));

    String errorMessage = messageSource.getMessage(
        VALIDATION_ERROR,
        null,
        VALIDATION_ERROR_DEFAULT_MESSAGE,
        LocaleContextHolder.getLocale()
    );

    return ResponseEntity.status(ex.getStatusCode())
        .body(ApiResponse.error(errors, errorMessage, VALIDATION_ERROR));
  }
}
