package com.test.config_service.domain;

import com.test.config_service.domain.model.Config;
import java.util.Collection;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ConfigService {

  private final ConfigRepository configRepository;

  public void createConfig(Config config) {
    configRepository.create(config);
  }

  public void updateConfig(Config config) {
    configRepository.update(config);
  }

  public Collection<Config> getAllConfigs() {
    return configRepository.getAllConfigs();
  }
}
