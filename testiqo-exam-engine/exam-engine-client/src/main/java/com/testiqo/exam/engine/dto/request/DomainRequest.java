package com.testiqo.exam.engine.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record DomainRequest(
    @NotNull(message = "{domain.name.not.null.empty.blank}")
        @NotEmpty(message = "{domain.name.not.null.empty.blank}")
        @NotBlank(message = "{domain.name.not.null.empty.blank}")
        String name) {}
