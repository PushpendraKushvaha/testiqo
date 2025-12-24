package com.testiqo.exam.engine.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record Topic(
    String name,
    @NotNull(message = "{uid.not.null.empty.blank}")
        @NotEmpty(message = "{uid.not.null.empty.blank}")
        @NotBlank(message = "{uid.not.null.empty.blank}")
        String uid) {}
