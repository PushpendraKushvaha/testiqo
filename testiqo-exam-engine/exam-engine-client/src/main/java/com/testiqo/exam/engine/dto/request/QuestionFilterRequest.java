package com.testiqo.exam.engine.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record QuestionFilterRequest(
    String search,
    boolean archive,
    String complexity,
    String topic,
    @NotNull(message = "{domain.not.null.empty.blank}")
        @NotEmpty(message = "{domain.not.null.empty.blank}")
        @NotBlank(message = "{domain.not.null.empty.blank}")
        String domain,
    int page,
    int size) {}
