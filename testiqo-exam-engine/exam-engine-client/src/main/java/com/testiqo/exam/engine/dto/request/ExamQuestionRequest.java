package com.testiqo.exam.engine.dto.request;

import java.util.List;

public record ExamQuestionRequest(String examUid, List<String> questionUids) {}
