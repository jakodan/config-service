package com.test.config_service;

import com.test.config_service.domain.model.Config;
import com.test.config_service.domain.model.domainobjects.MaxConnections;
import com.test.config_service.domain.model.domainobjects.MemberName;
import com.test.config_service.domain.model.domainobjects.Status;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ConfigFactory {

  public Config create() {
    var memberName = new MemberName("test");
    var maxConnections = new MaxConnections(10);
    var status = Status.ACTIVE;

    return new Config(memberName, maxConnections, status);
  }


}
