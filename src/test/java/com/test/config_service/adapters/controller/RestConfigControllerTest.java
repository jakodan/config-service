package com.test.config_service.adapters.controller;

import com.test.config_service.adapters.controller.dto.ConfigDto;
import com.test.config_service.adapters.repository.InMemoryConfigRepository;
import java.util.Collection;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.client.RestTestClient;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureRestTestClient
@DirtiesContext
class RestConfigControllerTest {

  @LocalServerPort
  private int port;

  @Autowired
  private RestTestClient restTestClient;

  @Autowired
  private InMemoryConfigRepository inMemoryConfigRepository;

  @BeforeEach
  void setUp() {
    inMemoryConfigRepository.clear();
  }

  @Test
  void shouldCreateConfig() {
    var configDto = new ConfigDto("test", 10, "ACTIVE");

    restTestClient.post()
        .uri("http://localhost:%s/api/v1/config".formatted(port))
        .body(configDto)
        .exchange()
        .expectBody(ConfigDto.class)
        .isEqualTo(configDto);

    restTestClient.get()
        .uri("http://localhost:%s/api/v1/config".formatted(port))
        .exchange()
        .expectBody(new ParameterizedTypeReference<Collection<ConfigDto>>() {
        })
        .isEqualTo(List.of(configDto));
  }

  @Test
  void shouldThrowBadRequest_whenInvalidMemberName() {
    var configDto = new ConfigDto("INVALID_MEMBER_NAME", 10, "ACTIVE");

    restTestClient.post()
        .uri("http://localhost:%s/api/v1/config".formatted(port))
        .body(configDto)
        .exchange()
        .expectStatus()
        .isEqualTo(400);
  }

  @Test
  void shouldUpdateConfig() {
    var configDto = new ConfigDto("test", 10, "ACTIVE");

    restTestClient.post()
        .uri("http://localhost:%s/api/v1/config".formatted(port))
        .body(configDto)
        .exchange()
        .expectBody(ConfigDto.class)
        .isEqualTo(configDto);

    var updatedConfig = new ConfigDto(configDto.getMemberName(), configDto.getMaxConnections() + 1,
        configDto.getStatus());

    restTestClient.put()
        .uri("http://localhost:%s/api/v1/config".formatted(port))
        .body(updatedConfig)
        .exchange()
        .expectBody(ConfigDto.class)
        .isEqualTo(updatedConfig);

    restTestClient.get()
        .uri("http://localhost:%s/api/v1/config".formatted(port))
        .exchange()
        .expectBody(new ParameterizedTypeReference<Collection<ConfigDto>>() {
        })
        .isEqualTo(List.of(updatedConfig));
  }
}
