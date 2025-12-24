package com.testiqo.exam.engine.dto.response;

import com.testiqo.exam.engine.enums.ComplexityEnum;
import com.testiqo.exam.engine.enums.QuestionTypeEnum;

public record QuestionsResponse(
    String uid,
    String question,
    QuestionTypeEnum type,
    Integer marks,
    Boolean theoretical,
    Boolean archive,
    ComplexityEnum complexity,
    DomainResponse domain,
    TopicResponse topic) {}
