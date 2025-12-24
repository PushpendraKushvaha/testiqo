package com.testiqo.exam.engine.dto.response;

import com.testiqo.exam.engine.enums.QuestionTypeEnum;
import java.util.List;

public record QuestionResponse(
    String uid,
    String question,
    QuestionTypeEnum type,
    DomainResponse domain,
    TopicResponse topic,
    List<QuestionMcqResponse> questionMcq) {}
