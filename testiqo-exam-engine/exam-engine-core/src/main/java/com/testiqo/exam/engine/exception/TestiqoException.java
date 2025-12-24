package com.testiqo.exam.engine.exception;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public class TestiqoException extends RuntimeException {

  private final int errorCode;
  private final String errorMessage;
}
