package com.test.config_service.domain.model.domainobjects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.test.config_service.domain.model.exceptions.InvalidDomainObjectException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class MaxConnectionsTest {

  @ParameterizedTest
  @ValueSource(ints = {0, 15, 32})
  void shouldCreateObject_whenMaxConnectionsWithinRange(int maxConnections) {
    var result = new MaxConnections(maxConnections);

    assertThat(result.getMaxConnections()).isEqualTo(maxConnections);
  }

  @ParameterizedTest
  @ValueSource(ints = {-1000, -1, 33, 1000})
  void shouldThrow_whenMaxConnectionsOutsideRange(int maxConnections) {
    assertThatThrownBy(() -> new MaxConnections(maxConnections))
        .isInstanceOf(InvalidDomainObjectException.class);
  }
}
