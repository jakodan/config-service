package com.test.config_service.domain.model;

import com.test.config_service.domain.model.domainobjects.MaxConnections;
import com.test.config_service.domain.model.domainobjects.MemberName;
import com.test.config_service.domain.model.domainobjects.Status;
import jakarta.annotation.Nonnull;
import lombok.Value;

@Value
public class Config {

  @Nonnull
  MemberName memberName;
  @Nonnull
  MaxConnections maxConnections;
  @Nonnull
  Status status;

  public String getMemberName() {
    return memberName.getMemberName();
  }

  public int getMaxConnections() {
    return maxConnections.getMaxConnections();
  }
}
