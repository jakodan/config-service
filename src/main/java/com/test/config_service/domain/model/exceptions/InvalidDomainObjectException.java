package com.test.config_service.domain.model.exceptions;

public class InvalidDomainObjectException extends RuntimeException {

  public InvalidDomainObjectException(String e) {
    super(e);
  }
}
