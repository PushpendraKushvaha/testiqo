package com.testiqo.exam.engine.dto.response;

import java.util.List;

public record DomainAndTopicWiseQuestionSummary(
    String domain, long total, List<TopicWiseQuestionSummary> topic) {}
