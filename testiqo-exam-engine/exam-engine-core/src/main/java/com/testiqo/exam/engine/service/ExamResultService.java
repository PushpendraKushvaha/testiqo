package com.testiqo.exam.engine.service;

import com.testiqo.exam.engine.dto.request.CalculateResultRequest;
import com.testiqo.exam.engine.dto.request.ResultFilterRequest;
import com.testiqo.exam.engine.dto.response.DomainWiseExamDetailsResponse;
import com.testiqo.exam.engine.dto.response.ExamResultResponse;
import com.testiqo.exam.engine.dto.response.ExamSuccessRatioResponse;
import com.testiqo.exam.engine.entity.ExamResult;
import com.testiqo.exam.engine.projection.DomainWiseExamSummary;
import java.util.List;
import org.springframework.data.domain.Page;

public interface ExamResultService {
  ExamResult save(ExamResult examResult);

  ExamResult findByUid(String uid);

  void update(ExamResult request);

  ExamResult calculateResult(CalculateResultRequest request);

  List<DomainWiseExamSummary> getDomainWiseExamConductSummary();

  DomainWiseExamDetailsResponse getExamResultPerDomain();

  ExamResultResponse getExamViewResults(String uid);

  ExamSuccessRatioResponse getExamSuccessRatio();

  Page<ExamResult> getExamResultByFilter(ResultFilterRequest resultFilterRequest);

  long getCorrectAnsCount(ExamResult examResult);

  long getInCorrectAnsCount(ExamResult examResult);
}
