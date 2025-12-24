package com.testiqo.exam.engine.dto.response;

import java.util.List;

public record ExamSuccessRatioResponse(double total, List<DomainWiseExamSuccessRatio> domain) {}
