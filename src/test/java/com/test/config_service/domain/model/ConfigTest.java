package com.test.config_service.domain.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.test.config_service.domain.model.domainobjects.MaxConnections;
import com.test.config_service.domain.model.domainobjects.MemberName;
import com.test.config_service.domain.model.domainobjects.Status;
import org.junit.jupiter.api.Test;

class ConfigTest {

  @Test
  void shouldThrow_whenMemberNameIsNull() {
    var maxConnections = new MaxConnections(10);
    var status = Status.ACTIVE;
    assertThatThrownBy(() -> new Config(null, maxConnections, status))
        .isInstanceOf(NullPointerException.class);
  }

  @Test
  void shouldThrow_whenMaxConnectionsIsNull() {
    var memberName = new MemberName("test");
    var status = Status.ACTIVE;
    assertThatThrownBy(() -> new Config(memberName, null, status))
        .isInstanceOf(NullPointerException.class);
  }

  @Test
  void shouldThrow_whenStatusIsNull() {
    var memberName = new MemberName("test");
    var maxConnections = new MaxConnections(10);
    assertThatThrownBy(() -> new Config(memberName, maxConnections, null))
        .isInstanceOf(NullPointerException.class);
  }
}
