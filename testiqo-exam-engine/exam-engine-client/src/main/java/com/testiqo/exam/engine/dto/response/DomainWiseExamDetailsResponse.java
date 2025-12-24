package com.testiqo.exam.engine.dto.response;

import java.util.List;

public record DomainWiseExamDetailsResponse(Integer total, List<DomainWiseExamDetails> summary) {}
