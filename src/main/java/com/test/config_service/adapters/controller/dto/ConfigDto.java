package com.test.config_service.adapters.controller.dto;

import com.test.config_service.domain.model.Config;
import com.test.config_service.domain.model.domainobjects.MaxConnections;
import com.test.config_service.domain.model.domainobjects.MemberName;
import com.test.config_service.domain.model.domainobjects.Status;
import java.util.Locale;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Value;

@Value
@Builder
@AllArgsConstructor
public class ConfigDto {

  String memberName;
  int maxConnections;
  String status;

  public static ConfigDto fromDomain(Config config) {
    return ConfigDto.builder()
        .memberName(config.getMemberName())
        .maxConnections(config.getMaxConnections())
        .status(config.getStatus().name())
        .build();
  }

  public Config toDomain() {
    var memberName = new MemberName(this.memberName);
    var maxConnections = new MaxConnections(this.maxConnections);
    var status = Status.fromString(this.status.toUpperCase(Locale.ROOT));

    return new Config(memberName, maxConnections, status);
  }
}
