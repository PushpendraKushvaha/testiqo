package com.testiqo.exam.engine.enums;

import lombok.Getter;

@Getter
public enum ComplexityEnum {
  EASY("Easy"),
  MEDIUM("Medium"),
  HARD("Hard");

  private final String name;

  ComplexityEnum(String name) {
    this.name = name;
  }
}
