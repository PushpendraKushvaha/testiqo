package com.testiqo.exam.engine.dto.request;

import com.testiqo.exam.engine.dto.Domain;
import jakarta.validation.constraints.NotNull;

public record ExamRequest(
    String name,
    String description,
    Integer duration,
    @NotNull(message = "{domain.not.null}") Domain domain,
    Integer totalMarks,
    Double passMarks,
    Boolean negativeScoringEnabled,
    Double deductionMarks) {}
