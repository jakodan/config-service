package com.test.config_service.adapters.controller;

import com.test.config_service.adapters.controller.dto.ConfigDto;
import com.test.config_service.domain.ConfigService;
import java.util.List;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/config")
@AllArgsConstructor
public class RestConfigController {

  private final ConfigService configService;

  @PostMapping
  public ConfigDto createConfig(@RequestBody ConfigDto configDto) {
    var config = configDto.toDomain();

    configService.createConfig(config);

    return configDto;
  }

  @PutMapping
  public ConfigDto updateConfig(@RequestBody ConfigDto configDto) {
    var config = configDto.toDomain();

    configService.updateConfig(config);

    return configDto;
  }

  @GetMapping
  public List<ConfigDto> getAllConfigs() {
    var configs = configService.getAllConfigs();

    return configs.stream().map(ConfigDto::fromDomain).toList();
  }
}
