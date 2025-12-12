package com.test.config_service.adapters.repository;

import com.test.config_service.domain.ConfigRepository;
import com.test.config_service.domain.model.Config;
import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryConfigRepository implements ConfigRepository {

  //force thread safety with ConcurrentHashMap (no dependency injection)
  private final Map<String, Config> configMap = new ConcurrentHashMap<>();

  public void create(Config config) {
    var result = configMap.putIfAbsent(config.getMemberName(), config);
    if (result != null) {
      throw new RuntimeException(
          "Config with memberName %s already exists".formatted(config.getMemberName()));
    }
  }

  public void update(Config config) {
    if (!configMap.containsKey(config.getMemberName())) {
      throw new RuntimeException(
          "No config with memberName %s found".formatted(config.getMemberName()));
    }

    configMap.put(config.getMemberName(), config);
  }

  public Collection<Config> getAllConfigs() {
    return configMap.values().stream().toList();
  }

  public void clear() {
    configMap.clear();
  }
}
