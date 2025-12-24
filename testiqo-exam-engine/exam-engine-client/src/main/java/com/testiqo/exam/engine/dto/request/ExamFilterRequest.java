package com.testiqo.exam.engine.dto.request;

public record ExamFilterRequest(
    boolean archive, String search, String domain, int page, int size) {}
