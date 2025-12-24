package com.testiqo.exam.engine.enums;

import lombok.Getter;

@Getter
public enum ResultCode {

  // One Thousand series is used for common result code
  SUCCESS(1001, "Success"),
  FAILED(1002, "Failed"),
  BAD_REQUEST(1003, "Bad Request"),
  SOMETHING_WENT_WRONG(1500, "Something went wrong"),

  // Two Thousand series is used for Question related result code
  QUESTION_NOT_FOUND(2002, "Question Not Found"),
  INVALID_QUESTION_OPTION_REQUEST(2003, "Invalid Option Request"),

  // Three Thousand series is used for domain result code
  DOMAIN_NOT_FOUND(3002, "Domain not found"),

  // Four Thousand series is used for topic result code
  TOPIC_NOT_FOUND(4002, "Topic not found"),

  // Five Thousand series is used for exam result code
  EXAM_NOT_FOUND(5002, "Exam not found"),
  EXAM_CODE_NOT_FOUND(5003, "Exam code not found"),
  CONSTRAINT_VIOLATION(1004, "Constraint Violation"),

  // Seven Thousand series is used for examResult result code
  EXAM_VIEW_RESULT_NOT_FOUND(7002, "No data found for result"),
  CONDUCTED_EXAMS_NOT_FOUND(7003, "No data found for exams"),

  // Six Thousand series is used for exam-question result code
  EXAM_QUESTION_NOT_FOUND(6002, "Exam Question not found"),
  INVALID_OPERATION(1005, "Invalid Operation");

  private final int value;
  private final String name;

  ResultCode(int value, String name) {
    this.value = value;
    this.name = name;
  }
}
