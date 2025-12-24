package com.testiqo.exam.engine.dto.response;

public record ExamResponse(
    String uid,
    String name,
    String description,
    Integer duration,
    Integer totalMarks,
    Double passMarks,
    String examCode,
    DomainResponse domain,
    Boolean negativeScoringEnabled,
    Double deductionMarks) {}
