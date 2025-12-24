package com.testiqo.exam.engine.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

public record CalculateResultRequest(
    @NotNull(message = "{uid.not.null.empty.blank}")
        @NotEmpty(message = "{uid.not.null.empty.blank}")
        @NotBlank(message = "{uid.not.null.empty.blank}")
        String uid,
    @NotNull(message = "{questionUid.not.null}")
        @NotEmpty(message = "{questionUid.not.empty}")
        @NotBlank(message = "{questionUid.not.blank}")
        String questionUid,
    @NotNull(message = "{optionUid.not.null}")
        @NotEmpty(message = "{optionUid.not.empty}")
        @NotBlank(message = "{optionUid.not.blank}")
        String optionUid,
    @Min(0) int questionNo,
    boolean skipped,
    boolean reviewRequired,
    boolean submitted) {}
