package com.testiqo.exam.engine.enums;

import lombok.Getter;

@Getter
public enum QuestionTypeEnum {
  MCQ("MCQ");

  private final String type;

  QuestionTypeEnum(String type) {
    this.type = type;
  }
}
