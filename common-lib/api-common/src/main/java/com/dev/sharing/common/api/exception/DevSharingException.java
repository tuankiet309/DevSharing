package com.dev.sharing.common.api.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class DevSharingException extends RuntimeException {
  private DevSharingExceptionIfo exceptionIfo;
  private Object[] args;
}
