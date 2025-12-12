package com.test.config_service.adapters.repository;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import com.test.config_service.ConfigFactory;
import com.test.config_service.domain.model.Config;
import com.test.config_service.domain.model.domainobjects.MaxConnections;
import com.test.config_service.domain.model.domainobjects.MemberName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InMemoryConfigRepositoryTest {

  private InMemoryConfigRepository repository;

  @BeforeEach
  void setUp() {
    repository = new InMemoryConfigRepository();
  }

  @Test
  void shouldCreateConfig() {
    var config = ConfigFactory.create();

    repository.create(config);

    var result = repository.getAllConfigs();

    assertThat(result).containsExactly(config);
  }

  @Test
  void shouldThrowIfConfigAlreadyExists() {
    var config = ConfigFactory.create();

    repository.create(config);

    assertThatThrownBy(() -> repository.create(config)).isInstanceOf(RuntimeException.class);
  }

  @Test
  void shouldUpdateConfig() {
    var config = ConfigFactory.create();

    repository.create(config);

    var newMaxConnections = new MaxConnections(config.getMaxConnections() + 1);
    var memberName = new MemberName(config.getMemberName());
    var updatedConfig = new Config(memberName, newMaxConnections, config.getStatus());

    repository.update(updatedConfig);

    var result = repository.getAllConfigs();

    assertThat(result).containsExactly(updatedConfig);
  }

  @Test
  void shouldThrow_whenConfigIsMissing() {
    var config = ConfigFactory.create();
    assertThatThrownBy(() -> repository.update(config))
        .isInstanceOf(RuntimeException.class);
  }

  @Test
  void shouldReturnUnmodifiableList() {
    var config = ConfigFactory.create();
    repository.create(config);

    var allConfigs = repository.getAllConfigs();

    assertThatThrownBy(() -> allConfigs.add(config))
        .isInstanceOf(UnsupportedOperationException.class);
  }
}
