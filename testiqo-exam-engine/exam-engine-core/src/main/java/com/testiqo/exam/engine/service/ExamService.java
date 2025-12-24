package com.testiqo.exam.engine.service;

import com.testiqo.exam.engine.dto.request.ExamFilterRequest;
import com.testiqo.exam.engine.dto.response.DomainWiseExamDetailsResponse;
import com.testiqo.exam.engine.dto.response.ViewExamResponse;
import com.testiqo.exam.engine.entity.Exam;
import org.springframework.data.domain.Page;

public interface ExamService {
  Exam save(Exam exam);

  Exam update(Exam exam);

  void delete(String uid);

  Exam findByUid(String uid);

  Page<Exam> getByFilter(ExamFilterRequest examRequest);

  Exam findByExamCode(String examCode);

  ViewExamResponse getExamDetails(String uid);

  DomainWiseExamDetailsResponse getDomainWiseExamSummary();
}
