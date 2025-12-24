package com.testiqo.exam.engine.dto.request;

import com.testiqo.exam.engine.dto.Exam;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record CandidateRequest(
    @NotNull(message = "{email.not.null}")
        @NotEmpty(message = "{email.not.empty}")
        @NotBlank(message = "{email.not.blank}")
        String email,
    @NotNull(message = "{candidate.not.null}")
        @NotEmpty(message = "{candidate.not.empty}")
        @NotBlank(message = "{candidate.not.blank}")
        String candidate,
    @NotNull(message = "{examCode.not.null}") Exam exam) {}
