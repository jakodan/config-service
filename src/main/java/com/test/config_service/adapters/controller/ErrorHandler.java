package com.test.config_service.adapters.controller;

import com.test.config_service.adapters.controller.dto.ErrorDto;
import com.test.config_service.domain.model.exceptions.InvalidDomainObjectException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class ErrorHandler extends ResponseEntityExceptionHandler {

  @ExceptionHandler(InvalidDomainObjectException.class)
  ResponseEntity<ErrorDto> handleInvalidDomainObject(RuntimeException e, WebRequest webRequest) {
    var error = new ErrorDto(e.getMessage());

    return ResponseEntity.badRequest()
        .body(error);
  }
}
