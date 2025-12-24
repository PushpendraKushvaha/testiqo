package com.testiqo.exam.engine.dto.response;

import java.util.List;

public record ViewExamResponse(
    String examUid,
    String name,
    String description,
    Integer duration,
    Integer totalMarks,
    Double passMarks,
    String examCode,
    List<QuestionResponse> question) {}
