package com.testiqo.exam.engine.dto.response;

import java.util.List;

public record QuestionSummaryResponse(
    long question, List<DomainAndTopicWiseQuestionSummary> summary) {}
