package com.testiqo.exam.engine.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record UpdateExamRequest(
    @NotNull(message = "{uid.not.null.empty.blank}")
        @NotEmpty(message = "{uid.not.null.empty.blank}")
        @NotBlank(message = "{uid.not.null.empty.blank}")
        String uid,
    String name,
    String description,
    Integer duration,
    Integer totalMarks,
    Double passMarks,
    Boolean negativeScoringEnabled,
    Double deductionMarks) {}
