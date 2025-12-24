package com.testiqo.exam.engine.dto.response;

import com.testiqo.exam.engine.enums.QuestionTypeEnum;
import java.util.List;

public record GetQuestionResponse(
    String examCode,
    String questionUid,
    String question,
    QuestionTypeEnum type,
    Integer remainingQuestion,
    List<GetQuestionMcqResponse> questionMcq) {}
