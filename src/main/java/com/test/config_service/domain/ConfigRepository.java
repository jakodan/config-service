package com.test.config_service.domain;

import com.test.config_service.domain.model.Config;

import java.util.Collection;

public interface ConfigRepository {

  void create(Config config);

  void update(Config config);

  Collection<Config> getAllConfigs();

}
