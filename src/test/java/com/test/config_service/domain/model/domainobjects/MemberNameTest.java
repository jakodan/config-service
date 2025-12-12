package com.test.config_service.domain.model.domainobjects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.test.config_service.domain.model.exceptions.InvalidDomainObjectException;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class MemberNameTest {

  @ParameterizedTest
  @ValueSource(strings = {"abc", "abc-123", "abc.def", "a1-b2.c3", "name-01.test"})
  void shouldAllowValidMemberName(String validMemberName) {
    var result = new MemberName(validMemberName);

    assertThat(result.getMemberName()).isEqualTo(validMemberName);
  }

  @ParameterizedTest
  @ValueSource(strings = {"-abc", ".xyz", "anc..def", "ABC", "abc_", "abc$", "abc-", "abc.", "@"})
  void shouldThrow_whenInvalidMemberName(String invalidMemberName) {
    assertThatThrownBy(() -> new MemberName(invalidMemberName))
        .isInstanceOf(InvalidDomainObjectException.class);
  }
}
