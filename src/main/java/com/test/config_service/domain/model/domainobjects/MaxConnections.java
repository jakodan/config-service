package com.test.config_service.domain.model.domainobjects;

import com.test.config_service.domain.model.exceptions.InvalidDomainObjectException;
import lombok.Value;

@Value
public class MaxConnections {

  private static final int MAX_CONNECTIONS = 32;
  private static final int MIN_CONNECTIONS = 0;

  int maxConnections;

  public MaxConnections(int maxConnections) {
    if (maxConnections < MIN_CONNECTIONS || maxConnections > MAX_CONNECTIONS) {
      throw new InvalidDomainObjectException(
          "Invalid maxConnections must be between %s and %s".formatted(MIN_CONNECTIONS,
              MAX_CONNECTIONS));
    }

    this.maxConnections = maxConnections;
  }
}
