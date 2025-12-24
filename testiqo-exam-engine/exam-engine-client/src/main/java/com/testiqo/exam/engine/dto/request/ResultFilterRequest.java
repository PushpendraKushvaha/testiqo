package com.testiqo.exam.engine.dto.request;

import java.time.LocalDateTime;

public record ResultFilterRequest(
    String examCode,
    String candidateName,
    String domain,
    LocalDateTime startDate,
    LocalDateTime endDate,
    int page,
    int size) {}
