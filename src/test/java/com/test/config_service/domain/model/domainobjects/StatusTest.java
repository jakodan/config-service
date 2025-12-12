package com.test.config_service.domain.model.domainobjects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.test.config_service.domain.model.exceptions.InvalidDomainObjectException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

class StatusTest {

  @ParameterizedTest
  @ValueSource(strings = {"active", "Active", "ACTIVE"})
  void shouldCreateStatus(String activeStatus) {
    var result = Status.fromString(activeStatus);

    assertThat(result).isEqualTo(Status.ACTIVE);
  }

  @ParameterizedTest
  @ValueSource(strings = {"test"})
  @NullAndEmptySource
  void shouldThrow_whenStatusIsInvalid(String invalidStatus) {
    assertThatThrownBy(() -> Status.fromString(invalidStatus))
        .isInstanceOf(InvalidDomainObjectException.class);
  }
}
