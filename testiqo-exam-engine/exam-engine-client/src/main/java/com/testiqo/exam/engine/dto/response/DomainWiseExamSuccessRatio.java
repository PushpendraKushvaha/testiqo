package com.testiqo.exam.engine.dto.response;

public record DomainWiseExamSuccessRatio(
    String name,
    int total,
    int totalPass,
    int totalFail,
    double passPercentage,
    double failPercentage) {}
