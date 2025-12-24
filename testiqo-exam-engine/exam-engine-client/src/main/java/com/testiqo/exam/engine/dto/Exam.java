package com.testiqo.exam.engine.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record Exam(
    @NotNull(message = "{examCode.not.null}")
        @NotEmpty(message = "{examCode.not.empty}")
        @NotBlank(message = "{examCode.not.blank}")
        String examCode) {}
