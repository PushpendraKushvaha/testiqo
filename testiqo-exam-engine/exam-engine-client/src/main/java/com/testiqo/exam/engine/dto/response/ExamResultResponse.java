package com.testiqo.exam.engine.dto.response;

import java.time.LocalDateTime;

public record ExamResultResponse(
    String uid,
    String email,
    Double marks,
    boolean passed,
    String candidate,
    String examCode,
    String domain,
    long correct,
    long incorrect,
    LocalDateTime startTime) {}
