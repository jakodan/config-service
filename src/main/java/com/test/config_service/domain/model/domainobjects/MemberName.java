package com.test.config_service.domain.model.domainobjects;

import com.test.config_service.domain.model.exceptions.InvalidDomainObjectException;
import java.util.regex.Pattern;
import lombok.Value;

@Value
public class MemberName {

  private static final String MEMBER_NAME_REGEX = "^[a-z0-9]+([-.][a-z0-9]+)*$";
  private static final Pattern MEMBER_NAME_PATTERN = Pattern.compile(MEMBER_NAME_REGEX);

  String memberName;

  public MemberName(String memberName) {
    if (memberName == null || !MEMBER_NAME_PATTERN.matcher(memberName).matches()) {
      throw new InvalidDomainObjectException(
          "Invalid memberName, must follow regex " + MEMBER_NAME_REGEX);
    }

    this.memberName = memberName;
  }
}
