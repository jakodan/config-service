package com.test.config_service.domain.model.domainobjects;

import com.test.config_service.domain.model.exceptions.InvalidDomainObjectException;

import java.util.Arrays;
import java.util.Locale;

public enum Status {
  ACTIVE, SUSPENDED, DECOMMISSIONED;

  public static Status fromString(String status) {
    if (status == null) {
      throw new InvalidDomainObjectException("status must not be null");
    }

    try {
      return Status.valueOf(status.toUpperCase(Locale.ROOT));
    } catch (IllegalArgumentException e) {
      throw new InvalidDomainObjectException(
          "Invalid status %s, allowed statuses=%s".formatted(status,
              Arrays.asList(Status.values())));
    }
  }
}
