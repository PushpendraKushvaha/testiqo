package com.testiqo.exam.engine.dto.request;

import com.testiqo.exam.engine.dto.Domain;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record TopicRequest(
    @NotNull(message = "{domain.not.null.empty.blank}") Domain domain,
    @NotNull(message = "{topic.name.not.null.empty.blank}")
        @NotEmpty(message = "{topic.name.not.null.empty.blank}")
        @NotBlank(message = "{topic.name.not.null.empty.blank}")
        String name) {}
